/**
 * Scoring Group Detail Tab View Model
 *
 * @author bretislav.kindl
 * @since 08.04.2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.ScoringGroupDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsScoringGroupDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupHistoryDataOTOModel'
	],
	stores: {
		scoringGroupHistoryGridStore: {
			type: 'bcGridStore',
			url: 'scoringGroup/readScoringGroupHistoryData.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.scoring.ScoringGroupHistoryDataOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					scoringGroupId: '{scoringGroupId}'
				},
				reader: {
					rootProperty: 'data.scoringGroupHistoryList'
				}
			}
		}
	},

	formulas: {
		detailTitle: {
			bind: {
				scoringGroupCode: '{scoringGroupDetailData.' + PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel.metadata.scoringGroupCode.name + '}'
			},
			get: function (data) {
				let title = PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTab.TITLE;
				if (data.scoringGroupCode) {
					title += '-' + data.scoringGroupCode;
				}
				return title;
			}
		},

		stateModificationVisibility: {
			bind: {
				permission: '{scoringGroupDetailData.' + PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel.metadata.scoringGroupStateModificationPermissionLevel.name + '}',
				isModificationPending: '{isModificationPending}'
			},
			get: function (data) {
				return (BC.utils.BehaviorUtils.isEnabled(data.permission))
					? !data.isModificationPending
					: false;

			}
		},

		stateButtonText: {
			bind: '{scoringGroupDetailData.' + PSAFS.modelGen.protocol.scoring.ScoringGroupDetailOTOModel.metadata.state.name + '}',
			get: function (value) {
				if (value && value.hasOwnProperty('text')) {
					return value.text;
				} else {
					return '';
				}
			}
		},
	},

	data: {
		scoringGroupTabMode: BC.utils.BehaviorUtils.modes.view,
		scoringGroupId: null,
		/** @param {PSAFS.protocol.scoring.ScoringGroupDetailOTO} data */
		scoringGroupDetailData: null,
		isModificationPending: null,

	}
});