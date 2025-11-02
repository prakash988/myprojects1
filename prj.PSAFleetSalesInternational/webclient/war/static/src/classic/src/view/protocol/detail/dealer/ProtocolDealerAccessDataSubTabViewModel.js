/**
 * Protocol Dealer Access Data Sub Tab ViewModel
 *
 * @author priyanka.khatawate
 * @since 06-10-2020
 */
Ext.define('PSAFS.view.protocol.detail.dealer.ProtocolDealerAccessDataSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolDealerAccessDataSubTabViewModel',

	requires: [
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessItemOTOModel'
	],

	stores: {
		dealerAccessStore: {
			type: 'bcStore',
			model: PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessItemOTOModel,
			proxy: undefined
		},

		dealerAccessComboStore: {
			type: 'bcStore',
			url: 'protocol/readProtocolDealers.json',
			proxy: {
				extraParams: {
					protocolId: '{protocolId}',
					excludedDealerIdList: '{excludedDealerIdList}',
					query: null
				}
			}
		}
	},

	formulas: {
		dealerGridHidden: {
			bind: '{dealerAccessSubTabRecord.protocolDealerAccessType}',
			get: function (data) {
				data = data || {};
				return data.id !== PSAFS.EnumMetadata.protocol.ProtocolDealerAccessType.constants.ACCESSIBLE_FOR_PARTICULAR_DEALERS.name;
			}
		},

		deleteButtonBehavior: {
			bind: {
				mode: '{dealerAccessSubTabMode}',
				dealerAccessDeactivationPermissionLevel: '{dealerAccessGridSelection.dealerAccessDeactivationPermissionLevel}',
				dealerAccessRemovalPermissionLevel: '{dealerAccessGridSelection.dealerAccessRemovalPermissionLevel}'
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (BC.utils.BehaviorUtils.isEnabled(data.dealerAccessDeactivationPermissionLevel) ||
					BC.utils.BehaviorUtils.isEnabled(data.dealerAccessRemovalPermissionLevel)) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},
	},

	data: {
		dealerAccessSubTabMode: BC.utils.BehaviorUtils.modes.view,
		dealerAccessSubTabRecord: null,
		dealerAccessGridSelection: null,
		excludedDealerIdList: []
	}
});