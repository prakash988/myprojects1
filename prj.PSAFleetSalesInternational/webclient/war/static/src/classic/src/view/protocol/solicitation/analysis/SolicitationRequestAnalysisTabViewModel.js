/**
 * Solicitation Request Analysis Tab ViewModel
 *
 * @author ilja.meleskevic
 * @since 15/11/2023
 */
Ext.define('PSAFS.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsSolicitationRequestAnalysisTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.mixin.field.IntegerFieldMixin',
		'BC.model.KeyValueModel',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'Ext.data.TreeStore',
		'Ext.data.proxy.Memory',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisTreeItemOTOModel'
	],

	stores: {
		marketStore: {
			type: 'bcKeyValueStore',
			url: 'protocolSolicitationAnalysis/readAvailableMarketList.json',
			tContext: '{tContext}'
		},

		mandantStore: {
			type: 'bcKeyValueStore',
			url: 'protocolSolicitationAnalysis/readAvailableMandantList.json',
			model: 'BC.model.KeyValueModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					marketId: '{filterITO.market.id}'
				}
			}
		},

		scoringGroupStore: {
			type: 'bcKeyValueStore',
			url: 'protocolSolicitationAnalysis/readAvailableScoringGroupList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					marketId: '{filterITO.market.id}',
					mandantId: '{filterITO.mandant.id}'
				}
			}
		},

		gridStore: {
			type: 'bcGridStore',
			url: 'protocolSolicitationAnalysis/readProtocolSolicitationAnalysisBrowseView.json',
			model: 'PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisCarModelBrowseViewOTOModel',
			tContext: '{tContext}',
			pageSize: BC.mixin.field.IntegerFieldMixin.MAX_INT_VALUE,
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					scoringGroupId: '{protocolSolicitationAnalysisData.scoringGroup.id}',
					scoringGroupChangeRequestId: '{scoringGroupChangeRequestId}',
				},
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
				}
			},
		},

		treeGridStore: {
			type: 'tree',
			root: {
				expanded: true
			},
			rootVisible: false,
			proxy: {
				type: 'memory',
			},
			model: 'PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisTreeItemOTOModel'
		}
	},
	formulas: {
		marketBehavior: {
			bind: {
				marketFieldPermissionLevel: '{protocolSolicitationAnalysisData.marketFieldPermissionLevel}',
			},
			get: function (data) {
				const marketFieldPermissionLevel = data.marketFieldPermissionLevel;

				let marketBehavior;

				if (marketFieldPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					marketBehavior = BC.utils.BehaviorUtils.behaviors.HIDDEN;
				} else if (marketFieldPermissionLevel === BC.utils.BehaviorUtils.behaviors.DISABLED.name) {
					marketBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else {
					marketBehavior = BC.utils.BehaviorUtils.behaviors.ENABLED;


				}
				return marketBehavior;
			}
		},
		mandantBehavior: {
			bind: {
				market: '{filterITO.market}',
				mandantFieldPermissionLevel: '{protocolSolicitationAnalysisData.mandantFieldPermissionLevel}',

			},
			get: function (data) {
				const mandantFieldPermission = data.mandantFieldPermissionLevel;

				let mandantBehavior;

				if (mandantFieldPermission === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					mandantBehavior = BC.utils.BehaviorUtils.behaviors.HIDDEN;
				} else if (mandantFieldPermission === BC.utils.BehaviorUtils.behaviors.DISABLED.name) {
					mandantBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else {
					mandantBehavior = Ext.isEmpty(data.market)
						? mandantBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED
						: mandantBehavior = BC.utils.BehaviorUtils.behaviors.ENABLED
				}
				return mandantBehavior;
			}
		},

		scoringGroupBehavior: {
			bind: {
				market: '{filterITO.market}',
				mandant: '{filterITO.mandant}'
			},
			get: function (data) {
				let scoringGroupBehavior;
				if (!Ext.isEmpty(data.market) && !Ext.isEmpty(data.mandant)) {
					scoringGroupBehavior = BC.utils.BehaviorUtils.behaviors.ENABLED;
				} else {
					scoringGroupBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
				}
				return scoringGroupBehavior;
			}
		},

		isWarningMessageHidden: {
			bind: {
				gridHidden: '{gridHidden}',
				treeGridHidden: '{treeGridHidden}',
			},
			get: function (data) {
				return !(data.gridHidden && data.treeGridHidden);
			}
		},

		//warning message text
		warningMessageText: {
			bind: {
				protocolSolicitationAnalysisData: '{protocolSolicitationAnalysisData}',
				tabMode: '{tabMode}'
			},
			get: function (data) {
				let warningMessage = '&nbsp;';

				if (!Ext.isEmpty(data.protocolSolicitationAnalysisData)) {
					if (data.tabMode === BC.utils.BehaviorUtils.modes.view) {
						data.protocolSolicitationAnalysisData.currentScoringGroupAlreadySplittedWarning
							? warningMessage = '<span style="color:red">' + Ext.String.format(PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabViewModel.WARNINGMESSAGESPLIT, data.protocolSolicitationAnalysisData.scoringGroupSplittedAt, data.protocolSolicitationAnalysisData.scoringGroupSplittedByUserName, BC.utils.DateUtils.formatDate(data.protocolSolicitationAnalysisData.followupProtocolBaseConditionValidSince, BC.utils.DateUtils.formats.DATE_ONLY)) + '</span>'
							: warningMessage = '&nbsp;';
					} else {
						warningMessage = PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabViewModel.WARNINGMESSAGECHANGES;
					}
				}
				return warningMessage;
			}
		}
	},

	data: {
		tabMode: BC.utils.BehaviorUtils.modes.view,
		protocolSolicitationAnalysisData: null,
		scoringGroupChangeRequestExecutionData: null,
		scoringGroupChangeRequestId: null,
		filterITO: null,
		gridConfig: null,
		gridHidden: true,
		selectedRecord: null,
		drillDownDetail: false,
		newScoringGroup: false
	}
});