/**
 * FinancialApproval Email Configuration Dialog Controller
 *
 * @author bretislav.kindl
 * @since 29.09.2022
 */
Ext.define('PSAFS.view.admin.email.emailTemplateConfiguration.detail.EmailTemplateConfigurationDialogController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.psafsEmailTemplateConfigurationDialogController',

    requires: [
        'BC.i18n',
        'BC.utils.BehaviorUtils',
        'BC.utils.RecordUtils',
        'PSAFS.modelGen.admin.email.ChangedEmailTemplateConfigurationITOModel',
        'PSAFS.modelGen.admin.email.NewEmailTemplateConfigurationITOModel',
    ],

    onRefresh: function(){
        const v = this.getView();

        v.setLoading(true);

        const me = this,
            vm = this.getViewModel(),
            url = (this.isCreate(vm))
                ? 'admin/email/emailTemplateConfiguration/readEmailTemplateConfigurationDetailForNew.json'
                : 'admin/email/emailTemplateConfiguration/readEmailTemplateConfigurationDetail.json',
            params = (this.isCreate(vm))
                ? {}
                : { emailTemplateConfigurationId: vm.get('emailTemplateConfigurationId') };

        BC.utils.RequestUtils
            .ajax({
                url: url,
                params: BC.utils.RequestUtils.encodeRequestParams(params),
                tContext: vm.get('tContext')
            })
            .then(function (result) {
                /** @type{PSAFS.admin.email.EmailTemplateConfigurationDetailOTO} */
                const data = result.data;

                if (result.success === true && data) {
                    vm.set('emailTemplateConfigurationDetail', data);
                    me.lookupReference('htmlEditor').setValue(data.body);
                }

            }).always(v.setLoading.bind(v, false))
            .done();
    },

    /**
     * @param {Ext.button.Button} component
     * @param {Event} e
     */
    onEdit: function (component, e) {
        this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
    },

    /**
     * @param {Ext.button.Button} component
     * @param {Event} e
     */
    onCancelEdit: function (component, e) {
        if (this.getViewModel().get('dialogMode') === BC.utils.BehaviorUtils.modes.edit) {
            this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.view);
            this.onRefresh();
        } else {
            this.getView().destroy();
        }
    },

    onSave: function () {
        const me = this,
            v = this.getView();

        v.setLoading(true);

        if (!v.getForm().isValid()) {
            v.setLoading(false);
            return;
        }

        const vm = this.getViewModel(),
            url = (this.isCreate(vm))
                ? 'admin/email/emailTemplateConfiguration/createEmailTemplateConfiguration.json'
                : 'admin/email/emailTemplateConfiguration/modifyEmailTemplateConfiguration.json',
            params = (this.isCreate(vm))
                ? this.createNewEmailTemplateConfigurationITO(vm)
                : this.createChangedEmailTemplateConfigurationITO(vm);

        params.body = me.lookupReference('htmlEditor').getValue();

        this.doSave(url, params);
    },

    /**
     * @param {Ext.app.ViewModel} vm
     * @return {PSAFS.admin.email.NewEmailTemplateConfigurationITO}
     */
    createNewEmailTemplateConfigurationITO: function (vm) {
        /** @type {PSAFS.admin.email.NewEmailTemplateConfigurationITO} */
        const r = BC.utils.RecordUtils.getByTOMetadata(vm.get('emailTemplateConfigurationDetail'), PSAFS.modelGen.admin.email.NewEmailTemplateConfigurationITOModel.metadata);
        return r;
    },

    /**
     * @param {Ext.app.ViewModel} vm
     * @return {PSAFS.admin.email.ChangedEmailTemplateConfigurationITO}
     */
    createChangedEmailTemplateConfigurationITO: function (vm) {
        /** @type {PSAFS.admin.email.ChangedEmailTemplateConfigurationITO} */
        const r = BC.utils.RecordUtils.getByTOMetadata(vm.get('emailTemplateConfigurationDetail'), PSAFS.modelGen.admin.email.ChangedEmailTemplateConfigurationITOModel.metadata);
        return r;
    },

    /**
     * @param {Ext.button.Button} component
     * @param {Event} e
     */
    onDelete: function (component, e) {
        const me = this,
            v = me.getView(),
            vm = me.getViewModel();

        BC.Msg.confirm(
            BC.i18n.text.common.dlg.confirm.TITLE,
            PSAFS.i18n.text.common.msg.DELETE_ITEM_CONFIRMATION,
            function (button) {
                if (button === 'yes') {

                    v.setLoading();

                    const params = {
                        emailTemplateConfigurationId: vm.get('emailTemplateConfigurationId'),
                        changeTimestamp: vm.get('emailTemplateConfigurationDetail.changeTimestamp')
                    };

                    BC.utils.RequestUtils
                        .ajax({
                            url: 'admin/email/emailTemplateConfiguration/deleteEmailTemplateConfiguration.json',
                            params: BC.utils.RequestUtils.encodeRequestParams(params),
                        })
                        .then(function (result) {
                            if (result.success) {
                                v.fireEvent('datachanged');
                                v.destroy();
                            }
                        })
                        .always(v.setLoading.bind(v, false))
                        .done();
                }
            });
    },

    doSave: function (url, params) {
        
        const v = this.getView(),
            vm = this.getViewModel(),
            me = this;

        v.setLoading(true);

        BC.utils.RequestUtils
            .ajax({
                url: url,
                params: BC.utils.RequestUtils.encodeRequestParams(params),
                tContext: vm.get('tContext')
            })
            .then(function (result) {
                const data = result.data;

                if (result.success === true) {
                    if (me.isCreate(vm)) {
                        vm.set('emailTemplateConfigurationId', data.id);
                    }
                    v.fireEvent('datachanged');
                    vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
                    me.onRefresh();
                }
            })
            .always(v.setLoading.bind(v, false))
            .done();
    },

    /**
     * @param {Ext.app.ViewModel} vm
     * @returns {boolean}
     */
    isCreate: function (vm) {
        return (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create);
    },

    /**
     * @param {Ext.form.field.ComboBox} combo
     * @param {Object} newValue
     * @param {Object} oldValue
     */
    onMarketSelect: function (combo, newValue, oldValue) {
        const me = this,
            v = me.getView(),
            vm = me.getViewModel();

        if ((combo.hasFocus || (combo.picker && combo.picker.hasFocus)) && !vm.get('dialogMode') !== BC.utils.BehaviorUtils.modes.view) {
            v.lookupReference('emailTemplateContextCombo').clearValue();
            v.lookupReference('emailTemplateTypeCombo').clearValue();
        }
    },
    /**
     * @param {Ext.form.field.ComboBox} combo
     * @param {Object} newValue
     * @param {Object} oldValue
     */
    onEmailTemplateContextChanged: function (combo, newValue, oldValue) {
        const me = this,
            v = me.getView(),
            vm = me.getViewModel();

        if ((combo.hasFocus || (combo.picker && combo.picker.hasFocus)) && !vm.get('dialogMode') !== BC.utils.BehaviorUtils.modes.view) {
            v.lookupReference('emailTemplateTypeCombo').clearValue();
        }
    },
});