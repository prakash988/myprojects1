/**
 * Protocol Benefit Grid ViewModel
 *
 * @author petr.darbujan
 * @since 06.01.2023
 */
Ext.define('PSAFS.component.protocol.benefitGrid.ProtocolBenefitGridViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolBenefitGridViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.model.protocol.base.ProtocolBenefitOTOModel'
	],

	stores: {
		benefitListStore: {
			type: 'bcStore',
			model: 'PSAFS.model.protocol.base.ProtocolBenefitOTOModel',
			proxy: {
				type: 'memory'
			}
		},

		benefitComboStore: {
			type: 'bcGridStore',
			url: '{availableBenefitListUrl}',
			tContext: '{tContext}',
			model: PSAFS.model.protocol.base.ProtocolBenefitOTOModel,
			listeners: {
				responsedata: 'onBenefitComboStoreResponse',
				remove: function () {
					let a = 7;
				}
			},
			proxy: {
				extraParams: '{availableBenefitListExtraParams}'
			}
		}
	},

	formulas: {
		protocolBenefitCreateBtnBehavior: {
			bind: {
				subTabMode: '{mode}',
				permissionLevel: '{benefitListPermissionLevel}'
			},
			get: function (data) {
				return (data.subTabMode !== BC.utils.BehaviorUtils.modes.view && BC.utils.BehaviorUtils.isEnabled(data.permissionLevel))
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.HIDDEN;
			}
		},

		protocolBenefitDetailBtnBehavior: {
			bind: {
				subTabMode: '{mode}',
				selectedBenefitRecord: '{selectedBenefitRecord}',
				permissionLevel: '{benefitListPermissionLevel}'
			},
			get: function (data) {
				if (BC.utils.BehaviorUtils.isEnabled(data.permissionLevel)) {
					return (data.subTabMode && data.subTabMode !== BC.utils.BehaviorUtils.modes.view)
						? Ext.isEmpty(data.selectedBenefitRecord)
							? BC.utils.BehaviorUtils.behaviors.DISABLED
							: BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.HIDDEN;
				} else {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
			}
		},

		protocolBenefitRemoveBtnBehavior: {
			bind: {
				subTabMode: '{mode}',
				selectedBenefitRecord: '{selectedBenefitRecord}',
				permissionLevel: '{benefitListPermissionLevel}'
			},
			get: function (data) {
				if (BC.utils.BehaviorUtils.isEnabled(data.permissionLevel)) {
					return (data.subTabMode && data.subTabMode !== BC.utils.BehaviorUtils.modes.view)
						? Ext.isEmpty(data.selectedBenefitRecord)
							? BC.utils.BehaviorUtils.behaviors.DISABLED
							: BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.HIDDEN;
				} else {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
			}
		}
	},

	data: {
		mode: BC.utils.BehaviorUtils.modes.view,
		selectedBenefitRecord: null,
		availableBenefitListUrl: null,
		availableBenefitListExtraParams: null,
		benefitListPermissionLevel: BC.EnumMetadata.permissionLevel.constants.ENABLED.name
	}
});