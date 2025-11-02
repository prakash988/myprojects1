/**
 *
 * @author adam.dressler
 * @since 04.04.2019
 */
Ext.define('PSAFS.view.customer.advertisingSubsidy.ApplicationAdvertisingSubsidySubTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsApplicationAdvertisingSubsidySubTabController',

    onRefresh: function () {
        var store = this.getViewModel().getStore('applicationAdvertisingSubsidyStore');
        if (store) {
            store.reload()
        }
    },

    onApplicationAdvertisingSubsidyStoreLoad: function (store, response) {
        var vm = this.getViewModel(),
            applicationAdvertisingSubsidyId = vm.get('applicationAdvertisingSubsidyId');

        if (applicationAdvertisingSubsidyId){
            var applicationAdvertisingSubsidySelection = response.filter(function (bonus) {
                return bonus.get('carBonusApplicationId') === applicationAdvertisingSubsidyId
            });

            if (applicationAdvertisingSubsidySelection.length) {
                applicationAdvertisingSubsidySelection = applicationAdvertisingSubsidySelection[0];
            }

            this.getViewModel().set('applicationAdvertisingSubsidySelection', applicationAdvertisingSubsidySelection);
        }
    }
});