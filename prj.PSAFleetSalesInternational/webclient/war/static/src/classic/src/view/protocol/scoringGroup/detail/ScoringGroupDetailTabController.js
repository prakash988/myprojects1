/**
 * Scoring Group Detail Tab Controller
 *
 * @author bretislav.kindl
 * @since 04.08.2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsScoringGroupDetailTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'Ext.grid.column.Column',
		'Ext.grid.column.Number',
		'PSAFS.IconClassMap',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupHistoryItemOTOModel',
		'PSAFS.view.protocol.scoringGroup.detail.ScoringGroupHistoryDialog',
		'PSAFS.view.protocol.scoringGroup.detail.baseData.stateDialog.ScoringGroupStateModificationDialog',
		'PSAFS.view.protocol.solicitation.analysis.plugin.LevelColumnCollapsiblePlugin'
	],

	onRender: function () {
		const me = this,
			vm = me.getViewModel();

		// Make sure all the required formulae are evaluated first
		vm.notify();
		me.onRefresh();
	},

	onRefresh: function () {
		const v = this.getView();

		v.setLoading(true);

		const me = this,
			vm = me.getViewModel(),
			url = (vm.get('scoringGroupTabMode') === BC.utils.BehaviorUtils.modes.create)
				? 'scoringGroup/readScoringGroupDetailForNew.json'
				: 'scoringGroup/readScoringGroupDetail.json';

		let params = { scoringGroupId: vm.get('scoringGroupId') };

		BC.utils.RequestUtils.ajax({
			url: url,
			params: BC.utils.RequestUtils.encodeRequestParams(params)
		})
			.then(function (result) {
				/** @param {PSAFS.protocol.scoring.ScoringGroupDetailOTO} data */
				const data = result.data;

				if (result.success) {
					vm.set('scoringGroupDetailData', data);


					vm.set('scoringGroupId', data.scoringGroupId);
				}
			})
			.always(function () {
				v.setLoading(false);
			})
			.done();
	},

	/**
	 *
	 * @param {DataChanged} dataChangedArgs
	 */
	onSlaveTabDataChanged: function (dataChangedArgs) {
		this.onRefresh();

		const v = this.getView();
		if (v.hasListener('datachanged')) {
			v.fireEvent('datachanged', dataChangedArgs);
		}
	},

	/**
	 * @param {String} mode
	 */
	onSubTabModeChange: function (mode) {
		this.getViewModel().set('isModificationPending', (mode === BC.utils.BehaviorUtils.modes.create || mode === BC.utils.BehaviorUtils.modes.edit));
		this.lookupReference('statusButton').setDisabled(!(mode === BC.utils.BehaviorUtils.modes.view));
	},

	stateButtonClick: function () {
		const me = this,
			v = me.getView();
		let dlg = v.add({
			xtype: 'psafsScoringGroupStateModificationDialog'
		});
		dlg.on('datachanged', () => {
			v.fireEvent('datachanged');
			me.onRefresh();
		});
		dlg.show();
	},

	onScoringGroupBaseConditionDelete: function () {
		const v = this.getView(),
			vm = this.getViewModel(),
			params = {
				scoringGroupId: vm.get('scoringGroupDetailData.scoringGroupId'),
				changeTimestamp: vm.get('scoringGroupDetailData.changeTimestamp')
			};

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				v.setLoading(true);
				BC.utils.RequestUtils
					.ajax({
						url: 'scoringGroup/deleteScoringGroup.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params)
					})
					.then(function (result) {
						if (result.success) {

							if (v.hasListener('datachanged')) {
								v.fireEvent('datachanged');  // to refresh browse tab
							}
							if (result.success) {
								PSAFS.MainTabPanel.remove(PSAFS.MainTabPanel.getActiveTab())
							}
						}
					}).always(v.setLoading.bind(v, false))
					.done();
			}
		});
	},

	onScoringGroupHistory: function () {
		let me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			scoringGroupHistoryGridStore = vm.getStore('scoringGroupHistoryGridStore');

		let dlg = v.add({
			xtype: 'psafsScoringGroupHistoryDialog',
		});
		dlg.show();
		scoringGroupHistoryGridStore.load();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onScoringGroupHistoryDialogClose: function (component, e) {
		const dlg = component.up('bcDialogWindow');
		dlg.destroy();
	},

	/**
	 * @return {Ext.grid.column.Column[]}
	 */
	createStaticColumns: function () {
		const metaData = PSAFS.modelGen.protocol.scoring.ScoringGroupHistoryItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;

		return [
			getCol({
				text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.scoringGroupName.TEXT,
				tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.scoringGroupName.TOOLTIP,
				metadata: metaData.scoringGroupName,
				width: 200,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.carModelSetCode.TEXT,
				tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.carModelSetCode.TOOLTIP,
				metadata: metaData.carModelSetCode,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.carModelSetName.TEXT,
				tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.carModelSetName.TOOLTIP,
				metadata: metaData.carModelSetName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.validSince.TEXT,
				tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.validSince.TOOLTIP,
				metadata: metaData.validSince,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.validUntil.TEXT,
				tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.validUntil.TOOLTIP,
				metadata: metaData.validUntil,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.automaticScoringAllowed.TEXT,
				tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.automaticScoringAllowed.TOOLTIP,
				metadata: metaData.automaticScoringAllowed,
				cellTooltip: true,
				iconMapper: PSAFS.IconClassMap,
				iconOnly: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.automaticProtocolApprovalForDefaultLevelAllowed.TEXT,
				tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.automaticProtocolApprovalForDefaultLevelAllowed.TOOLTIP,
				metadata: metaData.automaticProtocolApprovalForDefaultLevelAllowed,
				cellTooltip: true,
				iconMapper: PSAFS.IconClassMap,
				iconOnly: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.minForcedManualSolicitationScoringPointThreshold.TEXT,
				tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.minForcedManualSolicitationScoringPointThreshold.TOOLTIP,
				metadata: metaData.minForcedManualSolicitationScoringPointThreshold,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.defaultProtocolValidityType.TEXT,
				tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.defaultProtocolValidityType.TOOLTIP,
				metadata: metaData.defaultProtocolValidityType,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.scoringGroupState.TEXT,
				tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.scoringGroupState.TOOLTIP,
				metadata: metaData.scoringGroupState,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.changedAt.TEXT,
				tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.changedAt.TOOLTIP,
				metadata: metaData.changedAt,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.changedByUserName.TEXT,
				tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.changedByUserName.TOOLTIP,
				metadata: metaData.changedByUserName,
				cellTooltip: true
			}),
		]

	},

	/**
	 *
	 * @param  {PSAFS.protocol.scoring.ScoringGroupProtocolTypeHistoryDescriptionOTO[]}  protocolTypeHistoryDescriptionList
	 * @return {Ext.grid.column.Column[]}
	 */
	createDynamicColumns: function (protocolTypeHistoryDescriptionList) {

		let dynamicColumns = [];

		protocolTypeHistoryDescriptionList.forEach((historyDescriptionListItem) => {
			dynamicColumns.push({
				text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.scoringLevel.TEXT + ' ' + historyDescriptionListItem.scoringLevel,
				tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.scoringLevel.TOOLTIP + ' ' + historyDescriptionListItem.scoringLevel,
				plugins: ['psafsLevelColumnCollapsiblePlugin'],
				menuDisabled: true,
				columns: [
					{
						xtype: 'gridcolumn',
						text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.protocolTypeNameFieldCode.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.protocolTypeNameFieldCode.TOOLTIP,
						dataIndex: historyDescriptionListItem.protocolTypeNameFieldCode,
						cellTooltip: false,
						width: 150,
						menuDisabled: true,

					},
					{
						xtype: 'numbercolumn',
						text: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.pointsFromFieldCode.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.scoringGroup.detail.ScoringGroupDetailTabController.column.pointsFromFieldCode.TOOLTIP,
						dataIndex: historyDescriptionListItem.pointsFromFieldCode,
						align: 'right',
						cellTooltip: false,
						width: 150,
						menuDisabled: true,
						renderer: function (value) {
							value = BC.utils.NumberUtils.numberFormat(value, BC.utils.NumberUtils.formats.DECIMAL);
							return value
								? ">= " + value
								: '';
						}

					}
				]
			})
		})
		return dynamicColumns;
	},

	/**
	 *
	 * @param {PSAFS.protocol.scoring.ScoringGroupHistoryDataOTO} data
	 * @return {*[]}
	 */
	createGridColumns: function (data) {
		const me = this,
			/** @type {Ext.grid.column.Column[]} */
			staticColumns = me.createStaticColumns(),
			/** @type {Ext.grid.column.Column[]} */
			dynamicColumns = me.createDynamicColumns(data.protocolTypeHistoryDescriptionList);

		let gridColumns = [];

		if (!Ext.isEmpty(staticColumns)) {
			staticColumns.forEach((staticColumn) => {
				gridColumns.push(staticColumn);
			});
		}

		if (!Ext.isEmpty(dynamicColumns)) {
			dynamicColumns.forEach((dynamicColumn) => {
				gridColumns.splice(gridColumns.length - 2, 0, dynamicColumn)
			})
		}

		return gridColumns;
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data
	 */
	onGridStoreResponseData: function (store, data) {
		const me = this,
			/** @type {PSAFS.protocol.scoring.ScoringGroupHistoryDataOTO} */
			d = data.data,
			grid = me.getView().lookupReference('scoringGroupHistoryDialog');

		d.scoringGroupHistoryList.forEach((record, i) => {
			for (const property in record) {
				if (Ext.isObject(record[property]) && property.toLowerCase().includes('valuemap')) {
					const valueMapItem = record[property];
					for (const dataIndex in valueMapItem) {
						d.scoringGroupHistoryList[i][dataIndex] = valueMapItem[dataIndex];
					}
				}
			}
		})

		grid.reconfigure(me.createGridColumns(d));
	},
});