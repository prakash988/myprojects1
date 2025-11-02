/**
 * Promote Action Toc Browse Grid Dialog Controller
 *
 * @author bretislav.kindl
 * @since 21.09.2022
 */
Ext.define('SDBP.view.planning.monetary.promoteActionToc.promoteActionTocBrowseGridDialog.PromoteActionTocBrowseGridDialogController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.sdbpPromoteActionTocBrowseGridDialogController',

    requires: [
        'BC.EnumMetadata',
        'BC.utils.RequestUtils'
    ],

    onRender: function () {
        const me = this,
            v = me.getView(),
            vm = me.getViewModel(),
            promoteActionVersionId = vm.get('promoteActionVersionId');


        if (promoteActionVersionId != null) {

            const grid = v.lookupReference('promoteActionTocBrowseGrid');
            const transactionSelectionPlugin = grid.getPlugin('promoteActionTocTransactionSelectionGridPlugin');
            vm.notify();

            transactionSelectionPlugin.startSalesTransactionAnd(function () {
                vm.set('gridConfigCode', SDBP.EnumMetadata.grid.PromoteActionAvailableTocTextBlockGridViewType.constants.DEFAULT.name);
                vm.notify();
            });

            return true;
        }


    },

    onRefresh: function () {
        this.getViewModel().getStore('gridStore').reload();
    },

    onClose: function (){
        this.getView().destroy();
    },

    onResponseData: function (store, result) {
        result.data.dummyPermission = BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
    },

    onSave: function (){
        const me = this,
            v = me.getView(),
            vm = me.getViewModel();

        v.setLoading(true);
        let params = {
            promoteActionVersionId: vm.get('promoteActionVersionId'),
            transactionId: vm.get('transactionId')
        };

        v.down('bcBrowseGridPanel').saveFlag = true;

        BC.utils.RequestUtils
            .ajax({
                url: 'textBlock/getNewPromoteActionTocTextBlockItemList.json',
                params: BC.utils.RequestUtils.encodeRequestParams(params),
                tContext: vm.get('tContext')
            })
            .then(function (result) {
                const data = result.data;

                if (result.success && data) {
                    if (v.hasListener('newTocItemList')) {
                        v.fireEvent('newTocItemList', data);
                    }
                    me.onClose();
                }
            }).always(v.setLoading.bind(v, false))
            .done();
    }
});