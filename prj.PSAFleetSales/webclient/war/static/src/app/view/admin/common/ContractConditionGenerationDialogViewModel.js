/**
 * ContractConditionGenerationDialogViewModel
 *
 * @author Sreeraj Rajappan
 * @since 14-08-2018
 */
Ext.define('PSAFS.view.admin.common.ContractConditionGenerationDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsContractConditionGenerationDialogViewModel',

	requires: [
		'BC.store.KeyValueStore'
	],

	stores: {
		templateTypeListStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableCustomerContractConditionTemplateTypeList.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},
		availableCustomerContractTypeListStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableCustomerContractTypeList.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},
		selectedCustomerContractTypeListStore: {}
    },

    data: {
		selectedTemplateType: null,
		isSaveBtnDisabled: true
	}
});