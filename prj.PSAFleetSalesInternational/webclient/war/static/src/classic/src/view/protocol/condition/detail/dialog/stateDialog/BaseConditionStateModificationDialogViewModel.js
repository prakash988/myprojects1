/**
 * Financial Approval State Modification Dialog View Model
 *
 * @author simon.kohout
 * @since 22.02.2022
 */
Ext.define('PSAFS.view.protocol.condition.detail.dialog.stateDialog.BaseConditionStateModificationDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsBaseConditionStateModificationDialogViewModel',

	requires: [
		'BC.store.KeyValueStore',
	],

	stores: {
		stateStore: {
			type: 'bcKeyValueStore',
			url: 'protocolBaseCondition/readAvailableProtocolBaseConditionStateList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					protocolBaseConditionId: '{protocolBaseConditionId}'
				}
			}
		}
	},
	data: {
		stateRecord: null
	}
});