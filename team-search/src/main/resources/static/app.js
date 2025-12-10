(function () {
    'use strict';

    angular
        .module('teamSearchApp', [])
        .controller('TeamSearchController', TeamSearchController);

    TeamSearchController.$inject = ['$http', '$timeout'];

    function TeamSearchController($http, $timeout) {
        var vm = this;

        vm.search = {
            service: '',
            product: '',
            paymentEngine: '',
            channel: ''
        };

        vm.results = [];
        vm.searched = false;
        vm.loading = false;

        vm.doSearch = function () {
            vm.searched = false;
            vm.loading = true;

            // build params only for non-empty values
            var params = {};
            if (vm.search.service) params.service = vm.search.service;
            if (vm.search.product) params.product = vm.search.product;
            if (vm.search.paymentEngine) params.paymentEngine = vm.search.paymentEngine;
            if (vm.search.channel) params.channel = vm.search.channel;

            $http.get('/api/teams/search', { params: params })
                .then(function (response) {
                    vm.results = response.data || [];
                })
                .catch(function (error) {
                    console.error('Error while searching', error);
                    vm.results = [];
                })
                .finally(function () {
                    // small delay to allow spinner to be visible for quick responses
                    $timeout(function () {
                        vm.loading = false;
                        vm.searched = true;
                    }, 150);
                });
        };

        vm.clear = function () {
            vm.search = {
                service: '',
                product: '',
                paymentEngine: '',
                channel: ''
            };
            vm.results = [];
            vm.searched = false;
            vm.loading = false;
        };
    }
})();
