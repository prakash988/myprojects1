/**
 * Protocol Leaser Sub Tab ViewModel
 *
 * @author priyanka.khatawate
 * @since 12-10-2020
 */
Ext.define('PSAFS.view.protocol.detail.leaser.ProtocolLeaserSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolLeaserSubTabViewModel',

	requires: [
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.protocol.leaser.ProtocolLeaserItemOTOModel'
	],

	stores: {
		leaserStore: {
			type: 'bcStore',
			model: 'PSAFS.modelGen.protocol.leaser.ProtocolLeaserItemOTOModel',
			proxy: {
				type: 'memory'
			}

		},

		leaserComboStore: {
			type: 'bcStore',
			url: 'protocol/readProtocolLeasers.json',
			proxy: {
				extraParams: {
					protocolId: '{protocolId}',
					excludedCustomerIdList: '{excludedCustomerIds}'
				}
			}
		}
	},


	formulas: {
		deleteButtonBehavior: {
			bind: {
				mode: '{subTabMode}',
				leaserDeactivationPermissionLevel: '{selectedRecord.leaserDeactivationPermissionLevel}',
				leaserRemovalPermissionLevel: '{selectedRecord.leaserRemovalPermissionLevel}'
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (BC.utils.BehaviorUtils.isEnabled(data.leaserDeactivationPermissionLevel) ||
					BC.utils.BehaviorUtils.isEnabled(data.leaserRemovalPermissionLevel)) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},

		leaserMandatoryBehavior: function (get) {
			const subTabMode = get('subTabMode'),
				leasersCount = get('leasersCount');

			return (subTabMode === BC.utils.BehaviorUtils.modes.view)
				? BC.utils.BehaviorUtils.behaviors.DISABLED
				: (leasersCount)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.DISABLED;
		},

		tcoCodeColumnHidden: {
			bind: '{protocolLeaserData.protocolLeaserTcoCodeFieldPermissionLevel}',
			get: function (protocolLeaserTcoCodeFieldPermissionLevel) {
				return !BC.utils.BehaviorUtils.isEnabled(protocolLeaserTcoCodeFieldPermissionLevel)
			}
		}
	},

	data: {
		subTabMode: BC.utils.BehaviorUtils.modes.view,
		protocolLeaserData: null,
		selectedRecord: null,
		leasersCount: 0,
		excludedCustomerIds: null,
		leaser: null    //selected leaser in dialog for adding a leaser
	}
});