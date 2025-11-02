/**
 * Manual Assign Car Model Dialog Controller
 *
 * @author priyanka.khatawate
 * @since 23-11-2020
 */
Ext.define('PSAFS.component.protocol.ManualAssignCarModelDialogController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.psafsManualAssignCarModelDialogController',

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

    onCarModelAssignDialogClose: function () {
        const me = this,
            dlg = me.getView();

        dlg.hide();
    },
});