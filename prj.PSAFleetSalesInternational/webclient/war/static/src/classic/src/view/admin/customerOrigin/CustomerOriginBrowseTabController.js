/**
 * Customer Origin Browse Tab Controller
 *
 * @author bretislav.kindl
 * @since 21.06.2021
 */
Ext.define('PSAFS.view.admin.customerOrigin.CustomerOriginBrowseTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsCustomerOriginController',

    requires: [
        'BC.i18n',
        'BC.utils.BehaviorUtils',
        'BC.utils.CommonUtils',
        'BC.utils.MessageUtils',
        'BC.utils.RecordUtils',
        'PSAFS.modelGen.admin.customerorigin.ChangedCustomerOriginITOModel',
        'PSAFS.modelGen.admin.customerorigin.CustomerOriginBrowseViewOTOModel',
        'PSAFS.modelGen.admin.customerorigin.CustomerOriginDetailOTOModel',
        'PSAFS.modelGen.admin.customerorigin.NewCustomerOriginITOModel'
    ],

    onRefresh: function(){
        this.getViewModel().getStore('gridStore').reload();
    },

    /**
     * @param {BC.data.GridStore} store
     * @param {Object} data  {
     */
    onGridStoreResponseData: function (store, data) {
        const vm = this.getViewModel(),
            /** @type {PSAFS.admin.customerorigin.CustomerOriginBrowseViewOTO} */
            d = data.data;

        vm.set(PSAFS.modelGen.admin.customerorigin.CustomerOriginBrowseViewOTOModel.metadata.customerOriginCreationPermissionLevel.name,
            d.customerOriginCreationPermissionLevel);
        vm.set(PSAFS.modelGen.admin.customerorigin.CustomerOriginBrowseViewOTOModel.metadata.customerOriginListExportPermissionLevel.name,
            d.customerOriginListExportPermissionLevel);
    },

    loadDetail: function (customerOriginId, mode) {
        const me = this,
            vm = me.getViewModel(),
            dlg = me.getView().getCustomerOriginDialog(),
            url = mode === BC.utils.BehaviorUtils.modes.create ?
                'customerOrigin/readCustomerOriginDetailForNew.json' : 'customerOrigin/readCustomerOriginDetail.json',
            modeLabel = mode === BC.utils.BehaviorUtils.modes.edit ? BC.i18n.text.common.btn.edit.LABEL :
                mode === BC.utils.BehaviorUtils.modes.create ? BC.i18n.text.common.btn.neu.LABEL : BC.i18n.text.common.btn.details.LABEL;
        let params = {};

        if (mode !== BC.utils.BehaviorUtils.modes.create) {
            params = {
                customerOriginId: customerOriginId
            }
        }

        vm.set('customerOriginId', customerOriginId);

        dlg.setTitle(vm.get('titleName') + " - " + modeLabel);
        dlg.show();
        dlg.setLoading(true);

        BC.utils.RequestUtils
            .ajax({
                url: url,
                tContext: vm.get('tContext'),
                params: BC.utils.RequestUtils.encodeRequestParams(params)
            })
            .then(function (result) {
                /**
                 * @type {PSAFS.admin.customerorigin.CustomerOriginDetailOTO} data
                 */
                const data = result.data;
                if (result.success && data) {

                    vm.set('dialogData', data);
                    vm.set('dialogMode', mode);

                    if (mode === BC.utils.BehaviorUtils.modes.create) {
                        vm.set('customerOriginId', data.customerOriginId);
                    }
                    vm.set(PSAFS.modelGen.admin.customerorigin.CustomerOriginDetailOTOModel.metadata.customerOriginDeletionPermissionLevel.name,
                        data.customerOriginDeletionPermissionLevel);
                    vm.set(PSAFS.modelGen.admin.customerorigin.CustomerOriginDetailOTOModel.metadata.marketFieldPermissionLevel.name,
                        data.marketFieldPermissionLevel);
                    vm.set(PSAFS.modelGen.admin.customerorigin.CustomerOriginDetailOTOModel.metadata.activeFieldPermissionLevel.name,
                        data.activeFieldPermissionLevel);
                    vm.set(PSAFS.modelGen.admin.customerorigin.CustomerOriginDetailOTOModel.metadata.customerCareFieldPermissionLevel.name,
                        data.customerCareFieldPermissionLevel);

                    vm.notify();
                }

            }).always(dlg.setLoading.bind(dlg, false))
            .done();
    },

    onMarketSelect: function (comboBox, selection) {
        const me = this,
            vm = me.getViewModel();
        vm.set('dialogData.market', selection.data);
    },

    onOpenNew: function () {
        const me = this,
            vm = me.getViewModel();

        vm.set('customerOriginId', null);
        vm.set('dialogData', null);
        me.loadDetail(null, BC.utils.BehaviorUtils.modes.create)
    },

    onOpenDetail: function (){
        const me = this,
            vm = me.getViewModel(),
            /**
             * @type {PSAFS.admin.customerorigin.CustomerOriginItemOTO}
             */
            selection = vm.get('selectedRecord').data;

        if (selection) {
            vm.set('customerOriginId', selection.customerOriginId);
            me.loadDetail(selection.customerOriginId, BC.utils.BehaviorUtils.modes.view);
        }
    },

    onDelete: function () {
        const me = this,
            v = me.getView(),
            vm = me.getViewModel(),
            changeTimestamp = vm.get('dialogData.changeTimestamp'),
            customerOriginId = vm.get('dialogData.customerOriginId');
        let params = {};

        params.changeTimestamp = changeTimestamp;
        params.customerOriginId = customerOriginId;

        BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
            if (button === 'yes') {
                v.setLoading(true);
                BC.utils.RequestUtils
                    .ajax({
                        url: 'customerOrigin/deleteCustomerOrigin.json',
                        params: BC.utils.RequestUtils.encodeRequestParams(params)
                    })
                    .then(function (result) {
                        if (result.success) {
                            BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
                                if (v.hasListener('datachanged')) {
                                    v.fireEvent('datachanged');
                                }
                                me.onCloseDialog();
                            });
                        }
                    }).always(v.setLoading.bind(v, false))
                    .done();
            }
        });
    },

    onEdit: function () {
        const me = this,
            vm = me.getViewModel(),
            titleName = vm.get('titleName'),
            dlg = me.getView().getCustomerOriginDialog();

        vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);

        dlg.setTitle(titleName + " - " + BC.i18n.text.common.btn.edit.LABEL);
    },

    createOriginRequestParams: function () {
        const me = this,
            vm = me.getViewModel(),
            dlgMode = vm.get('dialogMode'),
            /**
             * @type {PSAFS.admin.customerorigin.CustomerOriginDetailOTO} dialogData
             */
            dialogData = vm.get('dialogData');
        let /**
         * @type {PSAFS.admin.customerorigin.NewCustomerOriginITO|PSAFS.admin.customerorigin.ChangedCustomerBranchITO} params
         */
        r;

        if (dlgMode === BC.utils.BehaviorUtils.modes.edit) {
            r = BC.utils.RecordUtils.getByTOMetadata(dialogData, PSAFS.modelGen.admin.customerorigin.ChangedCustomerOriginITOModel.metadata);
        } else {
            r = BC.utils.RecordUtils.getByTOMetadata(dialogData, PSAFS.modelGen.admin.customerorigin.NewCustomerOriginITOModel.metadata);
        }
        return r;
    },

    onSave: function () {
        const view = this.getView(),
            me = this,
            vm = me.getViewModel(),
            dlg = me.getView().getCustomerOriginDialog(),
            dlgMode = vm.get('dialogMode'),
            params = me.createOriginRequestParams(),
            url = dlgMode === BC.utils.BehaviorUtils.modes.edit ?
                'customerOrigin/updateCustomerOrigin.json' : 'customerOrigin/createCustomerOrigin.json';

        if (!dlg.getForm().isValid()) {
            return;
        }

        dlg.setLoading();

        BC.utils.RequestUtils
            .ajax({
                url: url,
                tContext: vm.get('tContext'),
                params: BC.utils.RequestUtils.encodeRequestParams(params)
            })
            .then(function (result) {
                if (result.success) {
                    if (dlgMode === BC.utils.BehaviorUtils.modes.edit) {
                        me.loadDetail(vm.get('customerOriginId'), BC.utils.BehaviorUtils.modes.view);
                    } else {
                        me.loadDetail(result.data.id, BC.utils.BehaviorUtils.modes.view);
                    }
                    if (view.hasListener('datachanged')) {
                        view.fireEvent('datachanged');
                    }
                } else {
                    BC.utils.MessageUtils.showRequestResult(result);
                }

            }).always(dlg.setLoading.bind(dlg, false))
            .done();
    },

    onCancel: function () {
        const me = this,
            vm = me.getViewModel(),
            dialogMode = vm.get('dialogMode');

        if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
            me.onCloseDialog();
        } else {
            BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
                function (choice) {
                    if (choice === 'yes') {
                        me.loadDetail(vm.get('customerOriginId'), BC.utils.BehaviorUtils.modes.view);
                    }
                }
            );
        }
    },

    onCloseDialog: function () {
        const me = this,
            vm = me.getViewModel();
        vm.set('dialogData', null);
        vm.set('customerOriginId', null);
        this.getView().getCustomerOriginDialog().hide();
    }

});