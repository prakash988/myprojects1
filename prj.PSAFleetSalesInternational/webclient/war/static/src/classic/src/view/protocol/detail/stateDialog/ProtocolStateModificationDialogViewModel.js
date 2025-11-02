/**
 * TODO - add description
 *
 * @author simon.kohout
 * @since 22.02.2022
 */
Ext.define('PSAFS.view.protocol.detail.stateDialog.ProtocolStateModificationDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolStateModificationDialogViewModel',

	requires: [
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.protocol.base.ProtocolStateOTOModel'
	],

	stores: {
		protocolStateStore: {
			type: 'bcKeyValueStore',
			url: 'protocol/readAvailableProtocolStateModificationList.json',
			model: 'PSAFS.modelGen.protocol.base.ProtocolStateOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					protocolId: '{protocolId}'
				},
				reader: {
					listeners: {
						responsedata: function (reader, result) {
							/** @type {PSAFS.protocol.base.ProtocolStateOTO[] / BC.KeyValueOTO[]} */
							const data = result.data;

							if (result.success && data) {
								for (let i = 0; i < data.length; i++) {
									if (data[i].protocolState) {
										data[i].id = data[i].protocolState.id;
										data[i].text = data[i].protocolState.text;
									}
								}
							}
						}
					}
				}
			}
		},
		responsibleGroupStore: {
			type: 'bcStore',
			model: BC.model.KeyValueOTOModel,
			proxy: {
				type: 'memory',
			}
		}
	},
	data: {
		protocolStateRecord: null,
		skippedProtocolBusinessRuleValidationList: []
	}
});