/**
 * Bonus Grid Controller
 *
 * @author bretislav.kindl
 * @since 28.07.2021
 */
Ext.define('PSAFS.component.bonus.grid.BonusGridController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.psafsBonusGridController',

    requires: [
        'BC.utils.MessageUtils',
        'PSAFS.modelGen.bonus.BonusBrowseViewOTOModel'
    ],

    onRefresh: function(){
        const store = this.getStore('gridStore');

        if (store) {
            store.reload();
        }
    },

    /**
     * @param {BC.data.GridStore} store
     * @param {Object} data  {
     */
    onGridStoreResponseData: function (store, data) {
        const vm = this.getViewModel(),
            /** @type {PSAFS.bonus.BonusBrowseViewOTO} */
            d = data.data;

        vm.set(PSAFS.modelGen.bonus.BonusBrowseViewOTOModel.metadata.bonusCreationPermissionLevel.name, d.bonusCreationPermissionLevel);
        vm.set(PSAFS.modelGen.bonus.BonusBrowseViewOTOModel.metadata.bonusExportListPermissionLevel.name, d.bonusExportListPermissionLevel);
    },

    onBtnDetail: function (){
        const v = this.getView(),
            vm = this.getViewModel(),
            /**
             * @type {PSAFS.bonus.BonusItemOTO} data
             */
            data = vm.get('selectedRecord').getData(),
            bonusId = Ext.isObject(data) ? data.bonusId : null;

        PSAFS.MainTabPanel.openBonusDetailTab(bonusId);
    },

    onNewBonus: function (){
        const me = this,
            v = me.getView(),
            vm = me.getViewModel();
        let customerId = vm.get('customerId');
        if (Ext.isEmpty(customerId)) {
            v.setLoading(true);
            v.getBonusNewDialog().show();
        } else {
            PSAFS.MainTabPanel.openNewBonusDetailTab(customerId);
        }
    },

    onCancelDialog: function (){
        const me = this,
            v = me.getView();
        v.setLoading(false);
        v.getBonusNewDialog().hide();
    },

    onCreateNewDialog: function (){
        const me = this,
            v = me.getView(),
            vm = me.getViewModel(),
        dlg = v.getBonusNewDialog();
        let data = vm.get('selectedClient').getData();
        if(!Ext.isEmpty(data) && data.hasOwnProperty('id')){
            PSAFS.MainTabPanel.openNewBonusDetailTab(data.id);
        }
        v.setLoading(false);
        dlg.hide();
    }

});