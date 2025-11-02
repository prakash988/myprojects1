/**
 * Solicitation Request Analysis Tab Controller
 *
 * @author ilja.meleskevic
 * @since 15/11/2023
 */
Ext.define('PSAFS.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsSolicitationRequestAnalysisTabController',

	requires: [
		'BC.component.form.NumberField',
		'BC.component.grid.FilterNumberField',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.CommonUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.MessageUtils',
		'BC.utils.NumberUtils',
		'BC.utils.RecordUtils',
		'Ext.grid.column.Number',
		'Ext.tree.Column',
		'PSAFS.i18n',
		'PSAFS.modelGen.common.BigDecimalCellValueOTOModel',
		'PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisCarModelItemOTOModel',
		'PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisFilterITOModel',
		'PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisTreeItemOTOModel',
		'PSAFS.modelGen.protocol.solicitation.analysis.ScoringGroupChangeRequestExecutionDataITOModel',
		'PSAFS.modelGen.protocol.solicitation.analysis.ScoringGroupChangeRequestITOModel',
		'PSAFS.view.protocol.solicitation.analysis.dialog.SolicitationRequestAnalysisDialog',
		'PSAFS.view.protocol.solicitation.analysis.dialog.SolicitationRequestAnalysisDialogSplit',
		'PSAFS.view.protocol.solicitation.analysis.plugin.LevelColumnCollapsiblePlugin'
	],


	uses: [
		'BC.EnumMetadata',
		'PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisFilterOTOModel',
		'PSAFS.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab'
	],

	/**
	 * @private
	 */
	refreshPending: false,

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			marketId = BC.utils.RecordUtils.idOf(vm.get('filterITO.market'));


		let params = {};

		if (marketId) {
			params.filter = BC.utils.RecordUtils.getByTOMetadata(vm.get('filterITO'), PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisFilterITOModel.metadata);
		} else {
			params.filter = null;
		}

		v.setLoading(true);
		this.refreshPending = true;
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitationAnalysis/readProtocolSolicitationAnalysisFilter.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.solicitation.analysis.ProtocolSolicitationAnalysisFilterOTO} data */
				const data = result.data;

				if (result.success && data) {
					vm.set('protocolSolicitationAnalysisData', data);

					//open solicitation analysis treeGrid Drill Down view
					if (vm.get('drillDownDetail')) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							me.lookupReference('marketCombo').setValue(vm.data.filterITO.market);
							me.lookupReference('mandantCombo').setValue(vm.data.filterITO.mandant);
							me.lookupReference('scoringGroupCombo').setValue(vm.data.filterITO.scoringGroup);
						})
						me.processDrillDownRefresh();

						//open solicitation analysis browseGrid
					} else {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							if (data.market) {
								me.lookupReference('marketCombo').setValue(data.market);
								vm.set('filterITO.market', data.market);
							}
							if (data.mandant) {
								me.lookupReference('mandantCombo').setValue(data.mandant);
								vm.set('filterITO.mandant', data.mandant);
							}
							if (data.scoringGroup) {
								me.lookupReference('scoringGroupCombo').setValue(data.scoringGroup);
								vm.set('filterITO.scoringGroup', data.scoringGroup);
							}
						});
						me.processRefresh();
					}
				}
			})
			.always(function () {
				me.refreshPending = false;
				v.setLoading(false);
			})
			.done();
	},

	/**
	 *
	 * @param {String} scoringGroupChangeRequestId
	 */
	processBrowseGrid: function (scoringGroupChangeRequestId = null) {
		const vm = this.getViewModel();

		this.getBrowseGrid();
		vm.set('gridHidden', false);

		vm.set('scoringGroupChangeRequestId', scoringGroupChangeRequestId);
		vm.set('gridConfig', { gridConfigCode: PSAFS.EnumMetadata.grid.ProtocolAuthorizationCarModelGridViewType.constants.DEFAULT.name });
	},


	/**
	 * @param {Ext.data.Model} record
	 */
	getProtocolSolicitationAnalysisTreeItemList: function (record) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		v.setLoading(true);
		this.refreshPending = true;
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitationAnalysis/readProtocolSolicitationAnalysisTreeItemList.json',
				params: {
					scoringGroupId: vm.get('protocolSolicitationAnalysisData.scoringGroup.id'),
					carModelId: record.data.carModelId,
					parentItemType: record.data.itemType,
					parentItemId: record.data.itemId
				},
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.solicitation.analysis.ProtocolSolicitationAnalysisTreeItemOTO} data */
				const data = result.data;
				if (result.success && data) {
					//const parentNode = me.getViewModel().getStore('treeGridStore').findRecord('itemId', record.id);
					me.onGridStoreResponseData(me.getViewModel().getStore('treeGridStore'), { data: data })
					data.forEach((childNode, i) => {
						record.appendChild(data[i]);
					});

					record.loadCount = 1;
				}
			})
			.always(function () {
				me.refreshPending = false;
				v.setLoading(false);
			})
			.done();
	},


	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onMarketChange: function (component, newValue, oldValue) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			store = vm.getStore('marketStore');
		if (!me.refreshPending) {
			if (component.hasFocus || (component.picker && component.picker.hasFocus)) {
				const selectedRecord = store.findRecord('id', newValue);

				vm.set('filterITO.mandant', null);
				me.lookupReference('mandantCombo').reset();
				vm.set('filterITO.scoringGroup', null);
				me.lookupReference('scoringGroupCombo').reset();
				me.resetFilterData();
				vm.set('filterITO.market', selectedRecord.data);
			}
		}
	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 */
	onMandantChange: function (component, newValue) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			store = vm.getStore('mandantStore');
		if (!me.refreshPending) {
			if (component.hasFocus || (component.picker && component.picker.hasFocus)) {
				const selectedRecord = store.findRecord('id', newValue);

				me.lookupReference('scoringGroupCombo').reset();
				vm.set('filterITO.scoringGroup', null);

				me.resetFilterData();

				vm.set('filterITO.mandant', selectedRecord.data);
			}
		}
	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onScoringGroupChange: function (component, newValue, oldValue) {
		const me = this,
			vm = me.getViewModel(),
			store = vm.getStore('scoringGroupStore');
		if (!me.refreshPending) {
			if (component.hasFocus || (component.picker && component.picker.hasFocus)) {
				const selectedRecord = store.findRecord('id', newValue);
				me.resetFilterData();

				vm.set('filterITO.scoringGroup', selectedRecord.data);
			}
		}
	},

	resetFilterData: function () {
		const vm = this.getViewModel(),
			m = PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisFilterOTOModel.metadata;

		vm.set('protocolSolicitationAnalysisData.' + m.carModelSetName.name, null);
		vm.set('protocolSolicitationAnalysisData.' + m.currentBaseConditionsActiveInDays.name, null);
		vm.set('protocolSolicitationAnalysisData.' + m.protocolSolicitationAnalysisTreeDataViewingPermissionLevel.name, BC.EnumMetadata.permissionLevel.constants.HIDDEN.name);
		vm.set('scoringGroupChangeRequestId', null);
		vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);

		vm.set('gridHidden', true);
	},

	onAnalyse: function () {
		const me = this,
			vm = me.getViewModel();
		if (!vm.get('drillDownDetail')) {
			this.getBrowseGrid();
		}
		this.onRefresh();
	},

	checkFilterValidity: function () {
		return !Ext.isEmpty(this.getViewModel().get('filterITO.scoringGroup'));
	},

	processRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		if (!me.checkFilterValidity()) {
			return;
		}

		if (!Ext.isEmpty(vm.get('protocolSolicitationAnalysisData.scoringGroupChangeRequestId'))
			&& BC.utils.BehaviorUtils.isEnabled(vm.get('protocolSolicitationAnalysisData.scoringGroupChangeRequestViewingPermissionLevel'))) {
			if (vm.get('newScoringGroup')) {
				vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);
				me.processBrowseGrid(vm.get('protocolSolicitationAnalysisData.scoringGroupChangeRequestId'));
			} else {
				BC.Msg.confirm(
					BC.i18n.text.common.dlg.confirm.TITLE,
					PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabController.msg.TEXT,
					function (button) {
						if (button === 'yes') {
							vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);
							me.processBrowseGrid(vm.get('protocolSolicitationAnalysisData.scoringGroupChangeRequestId'));
						} else {
							vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
							me.processBrowseGrid();
						}
					});
			}
		} else {
			vm.set('newScoringGroup', false);
			vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
			me.processBrowseGrid();
		}

	},

	processDrillDownRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		if (!me.checkFilterValidity()) {
			return;
		}

		v.setLoading(true);

		this.refreshPending = true;
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitationAnalysis/readProtocolSolicitationAnalysisTreeData.json',
				params: {
					scoringGroupId: vm.get('protocolSolicitationAnalysisData.scoringGroup.id')
				},
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.solicitation.analysis.ProtocolSolicitationAnalysisTreeDataOTO} data */
				const data = result.data;
				if (result.success && data) {
					data.data[0].children = null;

					const columns = me.createColumns(data.gridConfiguration)

					me.getTreePanel().reconfigure(columns);
					vm.set('gridHidden', false);

					me.onGridStoreResponseData(me.getStore('treeGridStore'), data);
					me.getStore('treeGridStore').setRoot({ children: data.data, expanded: true });
				}
			})
			.always(function () {
				me.refreshPending = false;
				v.setLoading(false);
			})
			.done();

		v.lookupReference('analyseButton').setDisabled(true);


	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			me = this,
			/** @type {PSAFS.protocol.solicitation.analysis.ProtocolSolicitationAnalysisCarModelBrowseViewOTO} */
			d = data.data;

		if (vm.get('drillDownDetail')) {
			d.forEach((record, i) => {
				for (const property in record) {
					if (Ext.isObject(record[property]) && property.toLowerCase().includes('valuemap')) {
						const valueMapItem = record[property];
						for (const dataIndex in valueMapItem) {
							d[i][dataIndex] = valueMapItem[dataIndex];
						}
					}
				}
			});
		} else {
			vm.set(PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisCarModelBrowseViewOTOModel.metadata.protocolSolicitationAnalysisCarModelListExportPermissionLevel.name, d.protocolSolicitationAnalysisCarModelListExportPermissionLevel);
			d.data.forEach((record, i) => {
				for (const property in record) {
					if (Ext.isObject(record[property]) && property.toLowerCase().includes('valuemap')) {
						const valueMapItem = record[property];
						for (const dataIndex in valueMapItem) {
							d.data[i][dataIndex] = valueMapItem[dataIndex];
						}
					}
				}
			});
		}
	},


	dynamicCellRenderer: function (value, meta, record) {
		const fieldType = BC.utils.RecordUtils.idOf(value.fieldType);

		//to clean cellEditing class to avoid rendering mistakes after data refresh
		meta.tdCls = '';

		if (fieldType === PSAFS.EnumMetadata.protocol.ProtocolSolicitationAnalysisFieldType.constants.CURRENT_DISCOUNT.name) {
			return BC.utils.NumberUtils.numberFormat(value.value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
		} else if (fieldType === PSAFS.EnumMetadata.protocol.ProtocolSolicitationAnalysisFieldType.constants.MANUAL_SOLICITATION_RATIO.name) {
			return (value && value.value)
				? BC.utils.NumberUtils.numberFormat(value.value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT) + '<span style="color:lightgray">' + ' (' + value.manualProtocolSolicitationCount + '/' + value.protocolSolicitationCount + ')' + '</span>'
				: '';
		} else if (fieldType === PSAFS.EnumMetadata.protocol.ProtocolSolicitationAnalysisFieldType.constants.AVERAGE_REQUESTED_DISCOUNT.name ||
			fieldType === PSAFS.EnumMetadata.protocol.ProtocolSolicitationAnalysisFieldType.constants.AVERAGE_APPROVED_DISCOUNT.name) {
			return BC.utils.NumberUtils.numberFormat(value.value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
			// return '<div>' + BC.utils.NumberUtils.numberFormat(value.value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT) + ' ' + '<i class="fas fa-long-arrow-up" style="transform: rotate(45deg)"</i>' + '</div>';

		} else if (fieldType === PSAFS.EnumMetadata.protocol.ProtocolSolicitationAnalysisFieldType.constants.NEW_DISCOUNT.name) {
			if (BC.utils.BehaviorUtils.isEnabled(value.modificationPermissionLevel)) {
				meta.tdCls += ' bc-editable-cell';
			}
			return value.dirty
				? '<span style="color:orange; padding-right: 20px;">' + BC.utils.NumberUtils.numberFormat(value.value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT) + '</span>'
				: '<span style="color:black; padding-right: 20px;">' + BC.utils.NumberUtils.numberFormat(value.value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT) + '</span>';
		} else {

			return BC.utils.NumberUtils.numberFormat(value.value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
		}
	},

	/**
	 * @param {BC.component.grid.GridPanel} grid
	 * @param {Ext.grid.column.Column[]} modifiedColumns
	 * @param {PSAFS.protocol.solicitation.analysis.ProtocolSolicitationAnalysisCarModelGridConfigurationOTO} modificationConfig
	 */
	onBeforeGridReconfigure: function (grid, modifiedColumns, modificationConfig) {

		this.createColumns(modificationConfig).forEach((column) => {
			modifiedColumns.push(column)
		})
	},

	/**
	 * @return {Ext.grid.column.Column[]}
	 */
	createStaticColumns: function () {
		const m = PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisCarModelItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;

		return [
			getCol({
				text: 'order',
				//text: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.column.carModelName.TEXT,
				//tooltip: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.column.carModelName.TOOLTIP,
				locked: true,
				metadata: m.sortOrder
			}),
			getCol({
				text: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.column.carModelCode.TEXT,
				tooltip: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.column.carModelCode.TOOLTIP,
				locked: true,
				metadata: m.carModelCode,
				cellTooltip: true,
				renderer: function (value, metaData, record) {
					const carModelState = record.data.carModelState;
					if (carModelState === PSAFS.EnumMetadata.protocol.ScoringGroupCarModelState.constants.OUTDATED.name) {
						return '<span style="color:red">' + value + '</span>';
					} else if (carModelState === PSAFS.EnumMetadata.protocol.ScoringGroupCarModelState.constants.NEW.name) {
						return '<span style="color:green">' + value + '</span>';
					} else {
						return value;
					}
				},

			}),
			getCol({
				text: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.column.carModelName.TEXT,
				tooltip: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.column.carModelName.TOOLTIP,
				locked: true,
				metadata: m.carModelName,
				cellTooltip: true,
				renderer: function (value, metaData, record) {
					const carModelState = record.data.carModelState;

					if (carModelState === PSAFS.EnumMetadata.protocol.ScoringGroupCarModelState.constants.OUTDATED.name) {
						return '<span style="color:red">' + value + '</span>';
					} else if (carModelState === PSAFS.EnumMetadata.protocol.ScoringGroupCarModelState.constants.NEW.name) {
						return '<span style="color:green">' + value + '</span>';
					} else {
						return value;
					}
				},
			}),
		];
	},

	CreateStaticTreeGridColumns: function () {
		const m = PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisTreeItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType,
			//itemTypes = PSAFS.EnumMetadata.ProtocolSolicitationAnalysisTreeItemType
			columns = [{
				xtype: 'treecolumn',
				sortable: false,
				//locked: true,
				width: 280,
				dataIndex: m.itemName.name,
				cellTooltipRenderer: function (recordValue, record) {
					let label = null;

					switch (record.get('itemType')) {
						case 'ZONE_MANAGER_SALES_AREA':
							label = PSAFS.i18n.text.protocolSolicitationAnalysisTreeItemType.ZONE_MANAGER_SALES_AREA;
							break;
						case 'DEALER_SALES_AREA':
							label = PSAFS.i18n.text.protocolSolicitationAnalysisTreeItemType.DEALER_SALES_AREA;
							break;
						case 'DEALER':
							label = PSAFS.i18n.text.protocolSolicitationAnalysisTreeItemType.DEALER;
							break;
						case 'DEALER_PERSON':
							label = PSAFS.i18n.text.protocolSolicitationAnalysisTreeItemType.DEALER_PERSON;
							break;
						default:
							label = null;
					}
					return (label)
						? label + ': ' + recordValue
						: recordValue;
				},

				renderer: function (value) {
					return value;
				},
			}];

		columns.push(
			getCol({
				text: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabController.column.itemName.TEXT,
				tooltip: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabController.column.itemName.TOOLTIP,
				locked: true,
				metadata: m.carModelCode,
				cellTooltip: true,
				renderer: function (value) {
					return value;
				},

			})
		)
		return columns;

	},

	/**
	 * @param {PSAFS.protocol.solicitation.analysis.ProtocolSolicitationAnalysisCarModelGridConfigurationOTO} modificationConfig
	 * @return {Ext.grid.column.Column[]} gridColumns
	 */
	createColumns: function (modificationConfig) {
		const me = this,
			vm = me.getViewModel(),
			isDrillDownDetail = vm.get('drillDownDetail'),
			scoringLevelGroupFieldDefinitionList = modificationConfig.scoringLevelGroupFieldDefinitionList,
			staticColumns = isDrillDownDetail
				? me.CreateStaticTreeGridColumns()
				: me.createStaticColumns();

		let gridColumns = [];

		staticColumns.forEach((staticColumn) => {
			gridColumns.push(staticColumn);
		});

		scoringLevelGroupFieldDefinitionList.forEach((scoringLevelGroupFieldDefinitionListItem) => {
			const mainColumn = {
				text: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabController.column.scoringLevel.TEXT + ' ' + scoringLevelGroupFieldDefinitionListItem.scoringLevel,
				tooltip: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabController.column.scoringLevel.TOOLTIP + ' ' + scoringLevelGroupFieldDefinitionListItem.scoringLevel,
				plugins: [{
					ptype: 'psafsLevelColumnCollapsiblePlugin',
					collapsed: true
				}],
				menuDisabled: true,
				columns: []
			};

			for (let i = 0; i < scoringLevelGroupFieldDefinitionListItem.groupFieldDefinitionList.length; i++) {
				const groupListItem = scoringLevelGroupFieldDefinitionListItem.groupFieldDefinitionList[i];

				const subColumn = {
					text: groupListItem.groupName || '&nbsp',
					tooltip: groupListItem.groupName,
					menuDisabled: true,
					columns: [],
					hidden: !Ext.isEmpty(groupListItem.groupName)
				};

				for (let j = 0; j < groupListItem.fieldDefinitionList.length; j++) {
					const item = groupListItem.fieldDefinitionList[j];
					let subColumnItem;

					if (isDrillDownDetail) {
						subColumnItem = me.createTreeGridColumn(item);
					} else {
						subColumnItem = me.createGridColumn(item);
						if (!Ext.isEmpty(groupListItem.groupName)) {
							subColumnItem.hidden = true;
						}
					}
					subColumn.columns.push(subColumnItem);
				}
				mainColumn.columns.push(subColumn);
			}
			gridColumns.push(mainColumn);
		})
		return gridColumns;
	},

	/**
	 * @param {PSAFS.protocol.solicitation.analysis.ProtocolSolicitationAnalysisGridFieldDefinitionOTO} item
	 * @return {Ext.grid.column.Number || Object}
	 */
	createGridColumn: function (item) {
		const me = this;
		return {
			xtype: 'numbercolumn',
			text: item.displayName,
			tooltip: item.tooltip,
			dataIndex: item.systemName,
			hideable: item.hideable,
			sortable: item.sortable,
			filterable: item.filterable,
			align: 'right',
			cellTooltip: false,
			width: item.width,
			menuDisabled: true,
			editor: {
				xtype: 'bcNumberField',
				submitLocaleSeparator: true,
				format: BC.utils.NumberUtils.formats.DECIMAL,
				fieldStyle: 'text-align:center;'
			},
			style: {
				'text-align': 'center'
			},
			filter: {
				xtype: 'bcFilterNumberField',
				filterValueIndex: PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.value.name,
				dataType: BC.utils.ComponentConstants.dataTypes.BigDecimal
			},
			renderer: function (value, meta, record) {
				// return me.dynamicCellRenderer(value, meta, record);
				if (!value) {
					return '';
					// } else if (Ext.isEmpty(value.value)) {
					// 	return '';
				} else {
					return me.dynamicCellRenderer(value, meta, record);
				}
			}
		};
	},

	/**
	 * @param {PSAFS.protocol.solicitation.analysis.ProtocolSolicitationAnalysisGridFieldDefinitionOTO} item
	 * @return {Ext.grid.column.Tree || Object}
	 */
	createTreeGridColumn: function (item) {
		const me = this;

		return {
			// xtype: 'treecolumn',
			xtype: 'numbercolumn',
			text: item.displayName,
			tooltip: item.tooltip,
			dataIndex: item.systemName,
			hideable: item.hideable,
			sortable: false,
			filterable: false,
			align: 'right',
			cellTooltip: true,
			width: item.width,
			menuDisabled: true,
			style: {
				'text-align': 'center'
			},

			renderer: function (value, meta, record) {
				if (Ext.isEmpty(value.value)) {
					return '';
				} else {
					return me.dynamicCellRenderer(value, meta, record);
				}
			}
		};
	},

	onChangeRequestCancellation: function () {
		const me = this;

		BC.Msg.confirm(
			BC.i18n.text.common.dlg.confirm.TITLE,
			PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabController.msg.onResetReview.TEXT,
			function (button) {
				if (button === 'yes') {
					me.cancelScoringGroupChangeRequest();
				}
			});
	},

	cancelScoringGroupChangeRequest: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		v.setLoading(true);
		this.refreshPending = true;
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitationAnalysis/cancelScoringGroupChangeRequest.json',
				params: {
					scoringGroupChangeRequestId: vm.get('protocolSolicitationAnalysisData.scoringGroupChangeRequestId'),
					changeTimestamp: vm.get('protocolSolicitationAnalysisData.scoringGroupChangeRequestChangeTimestamp')
				},
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				if (result.success && vm.data !== null) {
					vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}

			})
			.always(function () {
				me.refreshPending = false;
				v.setLoading(false);
			})
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onChangeRequestExecution: function (component, e) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		v.setLoading(true);

		this.refreshPending = true;
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitationAnalysis/readScoringGroupChangeRequestExecutionData.json',
				params: {
					scoringGroupChangeRequestId: vm.get('protocolSolicitationAnalysisData.scoringGroupChangeRequestId')
				},
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.solicitation.analysis.ScoringGroupChangeRequestExecutionDataOTO} data */
				const data = result.data;

				if (result.success && data) {
					vm.set('scoringGroupChangeRequestExecutionData', data)
					let dlg = v.add({
						xtype: 'psafsSolicitationRequestAnalysisDialogSplit',
					});
					dlg.on('executeChangeRequest', me.executeScoringGroupChangeRequest, me);
					dlg.show();
				}
			})
			.always(function () {
				me.refreshPending = false;
				v.setLoading(false);
			})
			.done();
	},

	executeScoringGroupChangeRequest: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		let params = {};

		/** @type{PSAFS.protocol.solicitation.analysis.ScoringGroupChangeRequestExecutionDataITO} data */
		const scoringGroupChangeRequestExecutionDataITO = {
			changeTimestamp: vm.get('protocolSolicitationAnalysisData.scoringGroupChangeRequestChangeTimestamp'),
			scoringGroupChangeRequestId: vm.get('protocolSolicitationAnalysisData.scoringGroupChangeRequestId'),
			validSince: vm.get('scoringGroupChangeRequestExecutionData.validSince'),
			validUntil: vm.get('scoringGroupChangeRequestExecutionData.validUntil'),
		};

		params.scoringGroupChangeRequestExecutionDataITO = BC.utils.RecordUtils.getByTOMetadata(scoringGroupChangeRequestExecutionDataITO, PSAFS.modelGen.protocol.solicitation.analysis.ScoringGroupChangeRequestExecutionDataITOModel.metadata);

		v.setLoading(true);

		this.refreshPending = true;
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitationAnalysis/executeScoringGroupChangeRequest.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {

				/** @type{PSAFS.common.ModificationResultOTO} data */
				const data = result.data;

				if (result.success && data) {
					if (data.message) {
						BC.utils.MessageUtils.showMsgBox(result.message);
					}
					if (data.success) {
						vm.set('protocolSolicitationAnalysisData.scoringGroupChangeRequestId', null);
						vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
						me.onRefresh();
					}
				}
			})
			.always(function () {
				me.refreshPending = false;
				v.setLoading(false);
			})
			.done();
	},


	onChangeRequestCreation: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		let dlg = v.add({
			xtype: 'psafsSolicitationRequestAnalysisDialog',
			viewModel: {
				data: {
					scoringGroupId: vm.get('protocolSolicitationAnalysisData.scoringGroup.id'),
				}
			},
		});
		dlg.on('modelsetselected', me.createScoringGroupChangeRequest, me);
		dlg.show();
	},

	/**
	 *
	 * @param {String || null} selectedModelSetId
	 */
	createScoringGroupChangeRequest: function (selectedModelSetId = null) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);

		let params = {};

		/** @type{PSAFS.protocol.solicitation.analysis.ScoringGroupChangeRequestITO} data */
		const scoringGroupChangeRequestITO = {
			carModelSetId: selectedModelSetId,
			scoringGroupId: BC.utils.RecordUtils.idOf(vm.get('filterITO.scoringGroup'))
		};

		params.scoringGroupChangeRequestITO = BC.utils.RecordUtils.getByTOMetadata(scoringGroupChangeRequestITO, PSAFS.modelGen.protocol.solicitation.analysis.ScoringGroupChangeRequestITOModel.metadata);

		v.setLoading(true);

		this.refreshPending = true;
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitationAnalysis/createScoringGroupChangeRequest.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				const data = result.data;
				vm.set('newScoringGroup', true);

				if (result.success && data) {
					me.onRefresh();
					vm.set('protocolSolicitationAnalysisData.scoringGroupChangeRequestId', BC.utils.RecordUtils.idOf(data));
					me.processBrowseGrid(BC.utils.RecordUtils.idOf(data));
				}
			})
			.always(function () {
				me.refreshPending = false;
				v.setLoading(false);
			})
			.done();
	},

	onChangeRequestViewing: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			scoringGroupChangeRequestId = vm.get('protocolSolicitationAnalysisData.scoringGroupChangeRequestId');

		vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);
		me.processBrowseGrid(scoringGroupChangeRequestId);
	},

	/**
	 *
	 * @param {String || Number} value
	 * @param {Object} field
	 * @returns {string}
	 */
	currentBaseConditionsActiveInDaysRenderer: function (value, field) {
		const me = this,
			vm = me.getViewModel(),
			currentActiveBCWarning = vm.get('protocolSolicitationAnalysisData.currentBaseConditionsActiveInDaysWarning'),
			textColor = vm.get('protocolSolicitationAnalysisData.currentBaseConditionsActiveInDaysWarning') ? 'red' : 'none',
			warningDays = PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabController.warning.DAYSAMOUNT,
			warningText = PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabController.warning.TEXT;

		field.setFieldStyle('text-wrap: none;');

		if (Ext.isEmpty(value)) {
			return '';
		} else if (currentActiveBCWarning) {
			return '<span style="color:' + textColor + ';">'
				+ value + ' ' + warningDays + '</span>' + ' ' + warningText
		} else {
			return '<span style="color:' + textColor + ';">' + value + ' ' + warningDays + '</span>'
		}
	},

	onTabClose: function () {
		const me = this,
			v = me.getView();

		BC.Msg.confirm(
			BC.i18n.text.common.dlg.confirm.TITLE,
			PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabController.msg.onTabClose.TEXT,
			function (button) {
				if (button === 'no') {
					me.cancelScoringGroupChangeRequest();
				}
				v.destroy();
			});
	},

	/**
	 *
	 * @param {Object} cell
	 */
	processCellEdit: function (cell) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			recordId = cell.record.id;

		v.setLoading(true);

		this.refreshPending = true;
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitationAnalysis/modifyScoringGroupChangeRequestCarModelDiscount.json',
				params: {
					scoringGroupChangeRequestId: vm.get('protocolSolicitationAnalysisData.scoringGroupChangeRequestId'),
					scoringGroupProtocolTypeId: cell.originalValue.scoringGroupProtocolTypeId,
					carModelId: cell.record.data.carModelId,
					discount: cell.value,
					changeTimestamp: cell.originalValue.changeTimestamp,
				},
			})
			.then(function (result) {

				/** @type{PSAFS.protocol.solicitation.analysis.ScoringGroupChangeRequestCarModelModificationResultOTO} data */
				const data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						me.processModificationResult(data, recordId);
					});

				} else {
					if (data.message) {
						BC.utils.MessageUtils.showMsgBox(result.message);
					}
				}
			})
			.always(function () {
				me.refreshPending = false;
				v.setLoading(false);
			})
			.done();
	},

	/**
	 * @param{PSAFS.protocol.solicitation.analysis.ScoringGroupChangeRequestCarModelModificationResultOTO} data
	 * @param recordId
	 * */
	processModificationResult: function (data, recordId) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		if (!Ext.isEmpty(data.currentItem)) {
			for (let fName in data.currentItem.analysisNewDiscountValueMap) {
				if (data.currentItem.analysisNewDiscountValueMap.hasOwnProperty(fName)) {
					data.currentItem[fName] = data.currentItem.analysisNewDiscountValueMap[fName];
				}
				vm.getStore('gridStore').getById(recordId).set(data.currentItem);
				vm.set('protocolSolicitationAnalysisData.scoringGroupChangeRequestExecutionPermissionLevel', data.scoringGroupChangeRequestExecutionPermissionLevel);
				vm.set('selectedRecord', data.currentItem);
			}
		}
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onOpenDrillDown: function (component, e) {
		const me = this,
			vm = me.getViewModel();

		PSAFS.MainTabPanel.openTab({
			xtype: 'psafsSolicitationRequestAnalysisTab',
			viewModel: {
				data: {
					tabMode: BC.utils.BehaviorUtils.modes.view,
					filterITO: vm.data.filterITO,
					drillDownDetail: true,

				}
			}
		});
	},


	/**
	 * @param {Ext.data.NodeInterface} component
	 */
	onBeforeItemExpand: function (component) {
		if (component.id != 'root' && component.loadCount === 0) {
			this.getProtocolSolicitationAnalysisTreeItemList(component);
		}
	},

	privates: {
		/**
		 * @property {BC.component.grid.BrowseGridPanel}
		 * @private
		 */
		__browseGrid: null,

		/**
		 * @return {BC.component.grid.BrowseGridPanel}
		 */
		getBrowseGrid: function () {
			return this.__browseGrid || (this.__browseGrid = this.getView().add(this.getView().browseGridConfig));
		},

		/**
		 * @property {PSAFS.component.tree.ExpandableTreePanel}
		 * @private
		 */
		__treePanel: null,

		/**
		 * @return {PSAFS.component.tree.ExpandableTreePanel}
		 */
		getTreePanel: function () {
			return this.__treePanel || (this.__treePanel = this.getView().add(this.getView().treePanelConfig));
		}
	}


});