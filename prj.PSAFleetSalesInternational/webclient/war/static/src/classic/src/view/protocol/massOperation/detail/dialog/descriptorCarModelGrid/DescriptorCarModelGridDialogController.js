/**
 * Descriptor Car Model Grid Dialog Controller
 *
 * @author bretislav.kindl
 * @since 27.06.2024
 */
Ext.define('PSAFS.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialogController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.psafsDescriptorCarModelGridDialogController',

    onRefresh: function(){
        const store = this.getViewModel().getStore('descriptorCarModelGridStore');
        if (store) {
            store.reload();
        }
    },

    /**
     * @param {BC.data.GridStore} store
     * @param {Object} data
     */
    onGridStoreResponseData: function (store, data) {
        const vm = this.getViewModel();

        /** @type {PSAFS.protocol.massoperation.ProtocolModificationDescriptorCarModelBrowseViewOTO} */
        const d = data.data;
        vm.set('protocolCode', d.protocolCode);
    },

    onClose: function () {
        this.getView().destroy();
    },
});