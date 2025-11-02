/**
 * Specific Assign Car Model Dialog Controller
 *
 * @author priyanka.khatawate
 * @since 20-11-2020
 */
Ext.define('PSAFS.component.protocol.SpecificAssignCarModelDialogController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.psafsSpecificAssignCarModelDialogController',


    onAssignProtocolCarModelDlgShow: function (cmp) {
        const combo = cmp.down('bcKeyValueCombo');
        if (combo) {
            combo.lastQuery = null;
        }
    },

    onAssignCarModel:function(){
        const v = this.getView(),
            vm = this.getViewModel(),
            /** @type {PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel} */
            selectedProtocolCarModel = vm.get('selectedProtocolCarModel'),
            protocolBaseConditionCarModelId = selectedProtocolCarModel.getId();

        v.fireEvent('save', selectedProtocolCarModel,protocolBaseConditionCarModelId);
    },

    reloadCarModelStore: function () {
        const me = this,
            vm = me.getViewModel(),
            store = vm.getStore('protocolCarModelStore');

        if (store) {
            store.reload();
        }
    },

    onOnlyOpenCarModelCheckBoxChange: function (c, newVal) {
        const me = this,
            vm = me.getViewModel();

        vm.set('onlyOpenCarModels', newVal);
        vm.notify();
        me.reloadCarModelStore();
    },

    onOnlySignificantCarModelCheckBoxChange: function (c, newVal) {
        const me = this,
            vm = me.getViewModel();

        vm.set('onlySignificantCarModels', newVal);
        vm.notify();
        me.reloadCarModelStore();
    },

    onCarModelAssignDialogClose: function () {
        const me = this,
            dlg = me.getView();

        dlg.hide();
    },
});