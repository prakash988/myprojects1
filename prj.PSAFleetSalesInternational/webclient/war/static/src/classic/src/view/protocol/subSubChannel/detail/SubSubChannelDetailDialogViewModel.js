/**
 * Sub Sub Channel Detail Dialog View Model
 *
 * @author bretislav.kindl
 * @since 09.05.2023
 */
Ext.define('PSAFS.view.protocol.subSubChannel.detail.SubSubChannelDetailDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsSubSubChannelDetailDialogViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n'
	],

	stores: {
		marketStore: {
			type: 'bcKeyValueStore',
			url: 'subSubChannel/readAvailableMarketList.json',
			tContext: '{tContext}'
		},
	},

	formulas: {
		dialogTitle: {
			bind: '{dialogMode}',
			get: function (dialogMode) {
				return PSAFS.i18n.text.view.protocol.subSubChannel.detail.SubSubChannelDetailDialog.TITLE + ' - ' + BC.utils.BehaviorUtils.getModeLabel(dialogMode);
			}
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
		}
	},

	data: {
		subSubChannelId: null,
		/** @type {PSAFS.protocol.channel.SubSubChannelDetailOTO|null} */
		dialogData: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view
	}
});