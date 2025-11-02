/**
 * CarModel Detail Tab Controller2
 *
 * @author User
 * @since 30-08-2019
 */
Ext.define('PSAFS.view.admin.model.CarModelDetailTabController2', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsCarModelDetailTabController2',

    requires: [
        'BC.i18n',
        'BC.utils.BehaviorUtils',
        'BC.utils.CommonUtils',
        'BC.utils.MessageUtils',
        'PSAFS.i18n',
        'PSAFS.modelGen.admin.CarModelDetailOTOModel'
    ],

    onRender: function () {
        var me = this,
            vm = me.getViewModel();

        // Make sure all the required formulae are evaluated first
        vm.notify();
        me.onRefresh();
    },

    onRefresh: function () {
        var me = this,
            vm = me.getViewModel(),
            v = me.getView(),
            mode = vm.get('tabMode'),
            url = mode === BC.utils.BehaviorUtils.modes.create ? 'admin/readCarModelDetailForNew.json' : 'admin/readCarModelDetail.json',
            params = {
                carModelId: vm.get('carModelId'),
                mandantContext: vm.get('mandantContext')
            };

        v.setLoading(true);

        BC.utils.RequestUtils
            .ajax({
                url: url,
                tContext: vm.get('tContext'),
                params: BC.utils.RequestUtils.encodeRequestParams(params),
                context: {
                    mandantContext: vm.get('mandantContext')
                }
            })
            .then(function (result) {
                /**
                 * @type{PSAFS.admin.CarModelDetailOTO} data
                 */
                var data = result.data;
                if (result.success && data) {

                    BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
                        vm.set('carModelDetail', data);
                       var metaData = PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata;
                        vm.set('tabMode', mode);

                        vm.set(metaData.carModelDeletionPermissionLevel.name, data.carModelDeletionPermissionLevel);
                        vm.set(metaData.carModelModificationPermissionLevel.name, data.carModelModificationPermissionLevel);
                        vm.set(metaData.affectedLcdvCodesReportGenerationPermissionLevel.name, data.affectedLcdvCodesReportGenerationPermissionLevel);
                        vm.set(metaData.carModelCopyingPermissionLevel.name, data.carModelCopyingPermissionLevel);
                    });
                }
            }).always(v.setLoading.bind(v, false))
            .done();
    },

    onSave: function () {
        var me = this,
            v = me.getView(),
            vm = me.getViewModel(),
            mode = vm.get('tabMode'),
            url = mode === BC.utils.BehaviorUtils.modes.create ? 'admin/createCarModel.json' : 'admin/modifyCarModel.json',
            carModelBody = this.lookupReference('carModelBody'),
            params = carModelBody.createCarModelITO();

        if(!carModelBody.isFormValid()){
            BC.utils.MessageUtils.showFormIsInvalid();
            return;
        }

        params.mandantContext = vm.get('mandantContext');
        if (mode === BC.utils.BehaviorUtils.modes.edit) {
            params.updateUsedCarModel = carModelBody.getViewModel().get('updateUsedCarModel');
        }

        v.setLoading(true);

        BC.utils.RequestUtils
            .ajax({
                url: url,
                params: BC.utils.RequestUtils.encodeRequestParams(params),
                tContext: vm.get('tContext'),
                context: {
                    mandantContext: vm.get('mandantContext')
                }
            })
            .then(function (result) {
                    if (result.success) {

                        BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

                            if (v.hasListener('datachanged')) {
                                v.fireEvent('datachanged');
                            }

                            if (mode === BC.utils.BehaviorUtils.modes.create) {
                                var data = result.data;
                                vm.set('carModelId', data.id);
                                vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
                                me.onRender();
                            }
                            else {
                                /**
                                 * @type {PSAFS.admin.CarModelModificationResultOTO}
                                 */
                                var modificationResult = result.data;

                                if (!modificationResult.success && modificationResult.carModelUsedInContracts) {
                                    Ext.MessageBox.show({
                                        msg: Ext.String.format(PSAFS.i18n.text.admin.model.detail.messagebox.msg.MODIFICATION_RESULT_MESSAGE, modificationResult.customerContractCount, modificationResult.carBonusApplicationCount),
                                        buttons: Ext.MessageBox.OKCANCEL,
                                        icon: Ext.MessageBox.WARNING,
                                        fn: function (btn) {
                                            if (btn === 'ok') {

                                                me.lookupReference('carModelBody').getViewModel().set('updateUsedCarModel', true);
                                                me.onSave();
                                            }
                                            else {
                                                vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);
                                            }
                                        }
                                    });
                                } else {
                                    vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
                                    me.onRender();
                                }
                            }
                        });
                    }
                    v.setLoading(false);
                }
            )
            .done();
    },

    onDelete: function () {
        var me = this,
            v = me.getView(),
            vm = me.getViewModel(),
            params = {};
        params.carModelId = vm.get('carModelId');
        params.mandantContext = vm.get('mandantContext');

        BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
            if (button === 'yes') {
                v.setLoading(true);
                BC.utils.RequestUtils
                    .ajax({
                        url: 'admin/deleteCarModel.json',
                        params: BC.utils.RequestUtils.encodeRequestParams(params),
                        tContext: vm.get('tContext'),
                        context: {
                            mandantContext: vm.get('mandantContext')
                        }
                    })
                    .then(function (result) {
                        if (result.success) {

                            BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

                                if (v.hasListener('datachanged')) {
                                    v.fireEvent('datachanged');
                                }

                                v.destroy();
                            });
                        }
                    })
                    .done();
            }
            else {
                v.setLoading(false);
            }
        });
    },

    onCancel: function () {
        var me = this,
            v = me.getView(),
            vm = this.getViewModel();

        Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (btn) {
            if (btn === 'yes') {
                if (vm.get('tabMode') === BC.utils.BehaviorUtils.modes.edit) {
                    vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
                    me.onRender();
                }
                else {
                    v.destroy();
                }
            }
        });
    },

    onEdit: function () {
        var me = this,
            v = me.getView(),
            vm = me.getViewModel();

        vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);
        v.lookupReference('psafsDeleteBtn').setHidden(true); //temporary bug fix
        v.lookupReference('psafsEditBtn').setHidden(true); //temporary bug fix
        vm.notify();
    },

    onCopyCarModel: function () {
        var me = this,
            v = me.getView(),
            vm = me.getViewModel();

        PSAFS.MainTabPanel.openTab(Ext.apply({
                viewModel: {
                    data: {
                        carModelId: vm.get('carModelId'),
                        tabMode: BC.utils.BehaviorUtils.modes.create,
                        mandantContext: vm.get('mandantContext')
                    }
                }
            }, v.getCarModelDetailTabConfig())
        );
    }
});