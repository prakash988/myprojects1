/**
 * Financial Approval Email Configuration Dialog View Model
 *
 * @author bretislav.kindl
 * @since 29.09.2022
 */
Ext.define('PSAFS.view.admin.email.emailTemplateConfiguration.detail.EmailTemplateConfigurationDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsEmailTemplateConfigurationDialogModel',

    requires: [
        'BC.model.KeyValueModel',
        'BC.store.KeyValueStore',
        'BC.utils.BehaviorUtils',
        'PSAFS.i18n'
    ],

    stores: {
        marketStore: {
            type: 'bcKeyValueStore',
            url: 'admin/email/emailTemplateConfiguration/readAvailableMarketList.json',
            tContext: '{tContext}',
            model: 'BC.model.KeyValueModel',
        },
        languageStore: {
            type: 'bcKeyValueStore',
            url: 'admin/email/emailTemplateConfiguration/readAvailableLanguageList.json',
            tContext: '{tContext}',
            model: 'BC.model.KeyValueModel',
        },
        emailTemplateContextStore: {
            type: 'bcStore',
            url: 'admin/email/emailTemplateConfiguration/readAvailableEmailTemplateContextList.json',
            tContext: '{tContext}',
            model: 'BC.model.LocalizedEnumModel',
            proxy: {
                extraParams: {
                    marketId: '{emailTemplateConfigurationDetail.market.id}'
                }
            }
        },
        emailTemplateTypeStore: {
            type: 'bcStore',
            url: 'admin/email/emailTemplateConfiguration/readAvailableEmailTemplateTypeList.json',
            tContext: '{tContext}',
            model: 'BC.model.LocalizedEnumModel',
            proxy: {
                extraParams: {
                    marketId: '{emailTemplateConfigurationDetail.market.id}',
                    emailTemplateContext: '{emailTemplateConfigurationDetail.emailTemplateContext.id}'
                }
            }
        },
    },

    formulas: {
        dialogTitle: {
            bind: '{dialogMode}',
            get: function (dialogMode) {
                return dialogMode === BC.utils.BehaviorUtils.modes.view
                    ? PSAFS.i18n.text.admin.email.emailTemplateConfiguration.detail.psafsEmailTemplateConfigurationDialogModel.TITLE
                    : PSAFS.i18n.text.admin.email.emailTemplateConfiguration.detail.psafsEmailTemplateConfigurationDialogModel.TITLE + ' - ' + BC.utils.BehaviorUtils.getModeLabel(dialogMode);
            }
        },
        emailTemplateContextFieldModeBehavior: {
            bind: {
                market: '{emailTemplateConfigurationDetail.market}'
            },
            get: function (val) {
                var market = val.market;
                if (market == null) {
                    return BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
                } else {
                    return BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly;
                }
            }
        },
        emailTemplateTypeFieldModeBehavior: {
            bind: {
                emailTemplateContext: '{emailTemplateConfigurationDetail.emailTemplateContext}'
            },
            get: function (val) {
                var emailTemplateContext = val.emailTemplateContext;
                if (emailTemplateContext == null) {
                    return BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
                } else {
                    return BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly;
                }
            }
        },
    },

    data: {
        dialogMode: BC.utils.BehaviorUtils.modes.view,
        emailTemplateConfigurationId: null,                             //it is required when the dialogMode is "view" or "edit"
        //private ------------------------------------------------------------------------------------
        emailTemplateConfigurationDetail: null
    }
});