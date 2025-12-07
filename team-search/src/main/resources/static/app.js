(function () {
    'use strict';

    angular
        .module('teamSearchApp', [])
        .controller('TeamSearchController', TeamSearchController);

    TeamSearchController.$inject = ['$http'];

    function TeamSearchController($http) {
        var vm = this;

        vm.search = {
            service: '',
            product: '',
            paymentEngine: '',
            channel: ''
        };

        vm.results = [];
        vm.searched = false;

        vm.doSearch = function () {
            var params = {};

            if (vm.search.service) {
                params.service = vm.search.service;
            }
            if (vm.search.product) {
                params.product = vm.search.product;
            }
            if (vm.search.paymentEngine) {
                params.paymentEngine = vm.search.paymentEngine;
            }
            if (vm.search.channel) {
                params.channel = vm.search.channel;
            }

            $http.get('/api/teams/search', { params: params })
                .then(function (response) {
                    vm.results = response.data;
                    vm.searched = true;
                }, function (error) {
                    console.error('Error while searching', error);
                    vm.results = [];
                    vm.searched = true;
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
        };
    }
})();
