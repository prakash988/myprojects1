/**
 * Protocol Accounting Definition Detail Dialog View Model
 *
 * @author bretislav.kindl
 * @since 24.05.2023
 */
Ext.define('PSAFS.view.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolAccountingDefinitionDetailDialogViewModel',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils'
	],

	// stores: {
	// 	marketStore: {
	// 		type: 'bcKeyValueStore',
	// 		url: 'subSubChannel/readAvailableMarketList.json',
	// 		tContext: '{tContext}'
	// 	},
	// },
	//
	formulas: {
		dialogTitle: function (get) {
			const dialogMode = get('dialogMode'),
				sourceProtocolAccountingDefinitionId = get('sourceProtocolAccountingDefinitionId');

			if (dialogMode === BC.utils.BehaviorUtils.modes.create && sourceProtocolAccountingDefinitionId) {
				return PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.TITLE + ' - ' + PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.title.REPLACE;
			}
			return PSAFS.i18n.text.protocol.accounting.detail.ProtocolAccountingDefinitionDetailDialog.TITLE + ' - ' + BC.utils.BehaviorUtils.getModeLabel(dialogMode);
		},

		maximalValidSince: {
			bind: {
				maximalValidSince: '{dialogData.maximalValidSince}',
				validUntil: '{dialogData.validUntil}'
			},
			get: function (data) {
				return (data.maximalValidSince) ? data.maximalValidSince : data.validUntil;
			}
		},

		minimalValidUntil: {
			bind: {
				maximalValidSince: '{dialogData.minimalValidUntil}',
				validSince: '{dialogData.validSince}'
			},
			get: function (data) {
				return (data.maximalValidSince) ? data.maximalValidSince : data.validSince;
			}
		},

		promoCodeValue: {
			bind: {
				promoCode: '{dialogData.promoCode}',
				dataValidUntil: '{dialogData.validUntil}'
			},
			get: function (data) {
				return {
					keyValue: data.promoCode,
					dataValidUntil: Ext.isDate(data.dataValidUntil) ? BC.utils.DateUtils.formatDate(data.dataValidUntil, BC.utils.DateUtils.formats.SERVER) : data.dataValidUntil
				};
			}
		},

		subSubChannelValue: {
			bind: {
				subSubChannel: '{dialogData.subSubChannel}',
				dataValidUntil: '{dialogData.validUntil}'
			},
			get: function (data) {
				return {
					keyValue: data.subSubChannel,
					dataValidUntil: Ext.isDate(data.dataValidUntil) ? BC.utils.DateUtils.formatDate(data.dataValidUntil, BC.utils.DateUtils.formats.SERVER) : data.dataValidUntil
				};
			}
		},
	},

	data: {
		protocolAccountingDefinitionId: null,
		sourceProtocolAccountingDefinitionId: null,
		subSubChannelId: null,
		promoCodeId: null,
		/** @type {PSAFS.protocol.accounting.ProtocolAccountingDefinitionDetailOTO|null} */
		dialogData: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view
	}
});