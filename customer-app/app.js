var app = angular.module('mallApp', []);
app.controller('CustomerController', function($scope, $http) {
  $scope.customers = [];
  $scope.customer = {};
  $scope.updateId = '';
  $scope.updateName = '';
  $scope.updatePhone = '';
  $scope.updateEmail = '';
  $scope.deleteId = '';

  var baseUrl = "http://localhost:8087/customers";

  $scope.fetchCustomers = function() {
    $http.get(baseUrl)
      .then(function(response) { $scope.customers = response.data; })
      .catch(function(err) { console.error(err); alert('Error fetching customers'); });
  };

  $scope.addCustomer = function() {
    $http.post(baseUrl, $scope.customer)
      .then(function(response) {
        $scope.fetchCustomers();
        $scope.customer = {};
        alert("Added customer!");
      })
      .catch(function(err) { console.error(err); alert('Error adding customer'); });
  };

  $scope.updateCustomer = function() {
    if (!$scope.updateId) { alert('Provide ID to update'); return; }
    var payload = {
      name: $scope.updateName,
      phone: $scope.updatePhone,
      email: $scope.updateEmail
    };
    $http.put(baseUrl + "/" + $scope.updateId, payload)
      .then(function(response) {
        $scope.fetchCustomers();
        $scope.updateId = $scope.updateName = $scope.updatePhone = $scope.updateEmail = '';
        alert("Updated customer!");
      })
      .catch(function(err) { console.error(err); alert('Error updating customer'); });
  };

  $scope.deleteCustomer = function() {
    if (!$scope.deleteId) { alert('Provide ID to delete'); return; }
    $http.delete(baseUrl + "/" + $scope.deleteId)
      .then(function(response) {
        $scope.fetchCustomers();
        $scope.deleteId = '';
        alert("Deleted customer!");
      })
      .catch(function(err) { console.error(err); alert('Error deleting customer'); });
  };

  // auto-load
  $scope.fetchCustomers();
});
