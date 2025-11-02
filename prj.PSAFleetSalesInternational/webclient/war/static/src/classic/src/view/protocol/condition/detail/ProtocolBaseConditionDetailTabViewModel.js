/**
 * Protocol Base Condition Detail Tab View Model
 *
 * @author bretislav.kindl
 * @since 14.04.2022
 */
Ext.define('PSAFS.view.protocol.condition.detail.ProtocolBaseConditionDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolBaseConditionDetailTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel',
		'PSAFS.modelGen.protocol.promocode.ProtocolBaseConditionHistoryItemOTOModel'
	],

	stores: {
		baseConditionHistoryGridStore: {
			type: 'bcGridStore',
			url: 'protocolBaseCondition/readProtocolBaseConditionHistoryBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.promocode.ProtocolBaseConditionHistoryItemOTOModel',
			proxy: {
				extraParams: {
					protocolBaseConditionId: '{protocolBaseConditionId}'
				}
			}
		}
	},

	formulas: {
		detailTitle: function (get) {
			const protocolBaseConditionName = get('protocolBaseConditionDetailData.protocolBaseConditionName');
			let title = PSAFS.i18n.text.view.protocol.condition.detail.ProtocolBaseConditionDetailTabViewModel.TITLE;
			if (Ext.isEmpty(protocolBaseConditionName)) {
				title += '-' + protocolBaseConditionName;
			}
			return title;
		},

		stateButtonText: {
			bind: '{protocolBaseConditionDetailData.' + PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.state.name + '}',
			get: function (value) {
				if (value && value.hasOwnProperty('text')) {
					return value.text;
				} else {
					return '';
				}
			}
		},

		stateModificationVisibility: {
			bind: {
				permission: '{protocolBaseConditionDetailData.' + PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.protocolBaseConditionStateModificationPermissionLevel.name + '}',
				isModificationPending: '{isModificationPending}'
			},
			get: function (data) {
				return (BC.utils.BehaviorUtils.isEnabled(data.permission))
					? !data.isModificationPending
					: false;

			}
		},
	},

	data: {
		baseConditionTabMode: BC.utils.BehaviorUtils.modes.view,
		protocolBaseConditionId: null,
		protocolBaseConditionDetailData: null,
		protocolBaseConditionDeletionPermissionLevel: null,
		protocolBaseConditionDataExportPermissionLevel: null,
		protocolBaseConditionTemplateGenerationPermissionLevel: null,
		defaultActiveTabPermissionName: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.viewProtocolBaseConditionBaseDataPermissionLevel.name,
		splitBaseCondition: null,
		isModificationPending: false
	}
});