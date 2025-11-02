/**
 * Retail-Forecasting - Kanale tab controller
 *
 * @author jakub.moravec
 * @since 19.10.2020
 */
Ext.define('HDSM.view.retailforecasting.RetailForecastingLimitsZieleTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmRetailForecastingLimitsZieleTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.retailforecast.LimitZielItemOTOModel',
		'HDSM.modelGen.retailforecast.RFLimitAndZielITOModel',
		'HDSM.modelGen.retailforecast.RFLimitAndZielParamsITOModel'
	],

	init: function () {
		const me = this,
			vm = me.getViewModel();

		vm.bind('{filterData}', function (filterData) {
			vm.getStore('limitsZieleStore').setRoot({ visible: false });
			vm.set('filterDataChanged', true);

			if (filterData.jahr && filterData.monat) {
				vm.set('filterAnwendenDisabled', false);
			} else {
				vm.set('filterAnwendenDisabled', true);
			}
		}, this, { deep: true });

		vm.bind({
			bindTo: '{filterData}',
			single: true
		}, function () {
			me.onRefresh();
		});
	},

	//It manages Edit button
	onEdit: function () {
		const vm = this.getViewModel();
		vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	//It manages Cancel button
	onCancel: function () {
		const me = this,
			vm = me.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (choice) {
			if (choice === 'yes') {
				if (vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.create) {
					me.onClose();
				} else {
					vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}
		});
	},

	onSave: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			limitsZieleStore = vm.getStore('limitsZieleStore'),
			/** @type HDSM.retailforecast.ForecastFilterDataOTO */
			filterData = vm.get('filterData'),
			/** @type HDSM.retailforecast.RFLimitAndZielITO */
			params = BC.utils.RecordUtils.getByTOMetadata(filterData, HDSM.modelGen.retailforecast.RFLimitAndZielITOModel.metadata);
		/** @type HDSM.retailforecast.DistrictMVZItemITO[] */
		let distriktMvzList = [],
			/** @type HDSM.retailforecast.RFLimitItemITO[] */
			limitList = [];

		view.setLoading(true);

		limitsZieleStore.getRoot().eachChild((child) => {
			me.resolveDistriktMvzNode(child, distriktMvzList);
		});

		limitsZieleStore.getRoot().eachChild((child) => {
			me.resolveLimitNode(child, limitList);
		});

		params.distriktMvzList = distriktMvzList;
		params.limitList = limitList;

		BC.utils.RequestUtils
			.ajax({
				url: 'retailforecasting/modifyRFLimitZielList.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				} else {
					view.setLoading(false);
				}
			})
			.done();
	},

	onRender: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel();

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'retailforecasting/readDefaultRFLimitAndZielFilterData.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type HDSM.retailforecast.RFLimitAndZielParamsOTO */
				const data = result.data;
				if (result.success && data) {
					vm.set('filterData', data);
				}
				view.setLoading(false);
			})
			.done();
	},

	onRefresh: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			MODELL_SET_COLUMN_INDEX = 1, // next to Ziele
			/** @type HDSM.retailforecast.RFLimitAndZielParamsOTO */
			filterData = vm.get('filterData'),
			/** @type HDSM.retailforecast.RFLimitAndZielParamsITO */
			params = BC.utils.RecordUtils.getByTOMetadata(filterData, HDSM.modelGen.retailforecast.RFLimitAndZielParamsITOModel.metadata);

		if (!view.down('bcFormPanel').isValid()) {
			// if filter form is not valid, do not request graph data
			return;
		}

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'retailforecasting/readRFLimitDistriktZiel.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type HDSM.retailforecast.RFLimitAndZielOTO */
				const data = result.data;

				if (result.success && data) {
					let treePanel = view.down('hdsmTreePanel'),
						headerContainer = treePanel.normalGrid.getHeaderContainer();

					if (JSON.stringify(vm.get('modellSetList')) !== JSON.stringify(data.modellSetList)) {
						// in case modelSetList has changed, we have to reconfigure it
						vm.set('modellSetList', data.modellSetList);
						headerContainer.remove(headerContainer.queryById(vm.get('modellSetColumnId')));
						vm.set('modellSetColumnId', headerContainer.insert(MODELL_SET_COLUMN_INDEX, me.createModellSetsColumn(data.modellSetList)).getId());
						treePanel.reconfigure();
						treePanel.getView().refresh();
					}

					vm.set('filterDataChanged', false);
					vm.set('limitModifyPermission', data.limitModifyPermission);

					me.flattenModellSetWertValues(data.data);

					vm.getStore('limitsZieleStore').setRoot({ children: data.data, expanded: true });
					vm.getStore('limitsZieleStore').setRootVisible(false);
				}
				view.setLoading(false);
			})
			.done();
	},

	/**
	 * Solves modified nodes
	 *
	 * @param {Ext.data.TreeModel} node
	 * @param {HDSM.retailforecast.RFLimitItemITO[]} limitItemList
	 */
	resolveLimitNode: function (node, limitItemList) {
		const me = this,
			/** @type HDSM.retailforecast.LimitZielItemOTO */
			data = node.getData();

		if (node.dirty && data.limitZielMark === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name) {
			/** @type HDSM.retailforecast.RFLimitItemITO */
			let limitItem = {
				idVertriebKanal: data.idItem,
				idDistrikt: null,
				idRegion: null,
				limitModelSet: [],
				nodeTyp: data.limitZielMark
			};

			switch (node.parentNode.get(HDSM.modelGen.retailforecast.LimitZielItemOTOModel.metadata.limitZielMark.name)) {
				case HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.DISTRIKT.name:
					limitItem.idRegion = node.parentNode.parentNode.get(HDSM.modelGen.retailforecast.LimitZielItemOTOModel.metadata.idItem.name);
					limitItem.idDistrikt = node.parentNode.get(HDSM.modelGen.retailforecast.LimitZielItemOTOModel.metadata.idItem.name);
					break;
				case HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.REGION.name:
					limitItem.idRegion = node.parentNode.get(HDSM.modelGen.retailforecast.LimitZielItemOTOModel.metadata.idItem.name);
					break;
			}

			for (let item in data.modelSetList) {
				if (node.modified.hasOwnProperty(item)) {
					limitItem.limitModelSet.push({
						modellSetId: data.modelSetList[item].idModellSet,
						wert: data[item]
					});
				}
			}

			limitItemList.push(limitItem);
		}
		node.eachChild((child) => {
			me.resolveLimitNode(child, limitItemList);
		});
	},

	/**
	 * Solves modified nodes
	 *
	 * @param {Ext.data.TreeModel} node
	 * @param {HDSM.retailforecast.DistrictMVZItemITO[]} distriktMvzList
	 */
	resolveDistriktMvzNode: function (node, distriktMvzList) {
		const me = this,
			/** @type HDSM.retailforecast.LimitZielItemOTO */
			data = node.getData();

		if (node.dirty && data.limitZielMark === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.DISTRIKT.name) {
			/** @type HDSM.retailforecast.DistrictMVZItemITO */
			let limitItem = {
				idDistrikt: data.idItem,
				mvz: data.distriktZiel
			};

			distriktMvzList.push(limitItem);
		}

		node.eachChild((child) => {
			me.resolveDistriktMvzNode(child, distriktMvzList);
		});
	},

	/**
	 * @param {HDSM.retailforecast.LimitZielModellSetOTO[]} modellSetList
	 * @returns {Ext.Component|Object|Ext.Component[]|Object[]} modellSetColumns
	 */
	createModellSetsColumn: function (modellSetList) {
		const getCol = function (config) {
			config.sortable = false;
			config.style = 'text-align: center; background:#f6f3f2; white-space:normal;';
			config.cls = 'hdsm-forecastingColumn hdsm-dynamicColumn';
			config.width = config.width || 77;
			return BC.utils.ClassicGridUtils.getColumnByType(config);
		};

		let modellSetColumns = [];

		for (let i = 0; i < modellSetList.length; i++) {
			modellSetColumns.push(
				getCol({
					text: modellSetList[i].modellSetName,
					metadata: {
						name: modellSetList[i].idModellSet.toString(),
						dataType: 'Integer'
					},
					editor: {
						xtype: 'bcNumberField',
						minValue: 0,
						listeners: {
							select: 'onSelect'
						}
					},
					renderer: 'onModellSetRender'
				})
			)
		}

		return {
			text: 'Modellset',
			columns: modellSetColumns
		}
	},

	/**
	 * @param {HDSM.retailforecast.LimitZielItemOTO[]} data
	 */
	flattenModellSetWertValues: function (data) {
		for (let i = 0; i < data.length; i++) {
			if (data[i].modelSetList) {
				for (let item in data[i].modelSetList) {
					if (!Ext.isEmpty(item)) {
						data[i][item] = data[i].modelSetList[item].wert;
					}
				}
			}
			if (data[i].children) {
				this.flattenModellSetWertValues(data[i].children);
			}
		}
	},

	/**
	 * @param {Ext.grid.plugin.CellEditing} editor
	 * @param {Object} context
	 */
	onBeforeHrEdit: function (editor, context) {
		const vm = this.getViewModel(),
			/** @type HDSM.retailforecast.LimitZielItemOTO */
			data = context.record.getData();

		if (context.field === HDSM.modelGen.retailforecast.LimitZielItemOTOModel.metadata.distriktZiel.name &&
			data.limitZielMark === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.DISTRIKT.name) {
			return vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.edit;
		}

		return vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.edit && data.modelSetList[context.field].isAvailableForVetriebKanal;
	},

	/**
	 * @param {Ext.grid.plugin.CellEditing} editor
	 * @param {Object} context
	 */
	onHrEdit: function (editor, context) {
		const diff = context.value - context.originalValue,
			nullSet = context.value === null,
			nodeTypes = HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants,
			metadata = HDSM.modelGen.retailforecast.LimitZielItemOTOModel.metadata;
		let rec = context.record,
			parent = context.record.parentNode;

		if (diff && context.field === metadata.distriktZiel.name) {
			rec.set('total', rec.get('total') + diff);
			while (!parent.isRoot()) {
				let result = parent.get(context.field) + diff,
					setNullInsteadOfZero = nullSet && result === 0;
				parent.set(context.field, setNullInsteadOfZero ? null : result);
				parent.set('total', parent.get('total') + diff);
				if (parent.get(metadata.limitZielMark.name) === nodeTypes.HAENDLER.name) {
					parent.eachChild((child) => {
						child.set('parentTotal', parent.get('total'));
					});
				}
				parent = parent.parentNode;
			}
		}
	},

	onModellSetRender: function (value, metadata, record) {
		/** @type HDSM.retailforecast.LimitZielItemOTO */
		const data = record.getData();

		if (data.modelSetList && data.modelSetList[metadata.column.dataIndex].isAvailableForVetriebKanal) {
			metadata.tdCls = 'bc-editable-cell';
		}

		return value;
	},

	onSelect: function (cell, record) {
		const vm = this.getViewModel(),
			data = record.getData(),
			dataIndex = cell.getPosition().column.dataIndex,
			cellObjectValue = data.modelSetList[dataIndex];

		if (vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.edit) {
			if (cellObjectValue && cellObjectValue.isAvailableForVetriebKanal &&
				cell.view.grid.findPlugin('bcCellEditingPlugin')) {
				cell.view.grid.findPlugin('bcCellEditingPlugin').completeEdit();
			}
		}
	},

	onDistrictRender: function (value, metadata, record) {
		/** @type HDSM.retailforecast.LimitZielItemOTO */
		const data = record.getData();

		if (data.limitZielMark === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.DISTRIKT.name) {
			metadata.tdCls = 'bc-editable-cell';
		}

		return value;
	},

	onDistrictSelect: function (cell, record) {
		const vm = this.getViewModel();
		let grid = cell.up('grid');
		if (vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.edit) {
			if (grid && grid.findPlugin('bcCellEditingPlugin')) {
				grid.findPlugin('bcCellEditingPlugin').completeEdit();
			}
		}
	},

	onExportClick: function () {
		let me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			/** @type HDSM.retailforecast.RFLimitAndZielParamsOTO */
			filterData = vm.get('filterData'),
			params = {};

		params.jahr = filterData.jahr;
		params.monat = filterData.monat;

		const requestConfig = {};
		BC.utils.ResourceUtils.generateAndDownloadDocument({
			renderTo: view.getEl(),
			tContext: vm.get('tContext'),
			requestConfig:
				Ext.Object.merge({
					url: `retailforecasting/readLimitsZieleReport.json`,
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					method: 'GET'
				}, requestConfig)
		}, true);
	},

	onIconColumnRender: function (value, metaData, record) {
		const data = record.getData();
		let color = 'grey';
		switch (data.limitZielMark) {
			case HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name:
			case HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.DISTRIKT.name:
				return '';
			default:
				if (record.firstChild) {
					if (record.firstChild.data.limitZielMark !== HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name) {
						return '';
					}
					if (record.firstChild.data.visible) {
						color = 'green';
					}
					return '<span class="fa-stack" style="color:' + color + ';font-size:8px"><span class="fa fa-circle-o fa-stack-2x"><strong class="fa-stack-1x" style="font-size:11px;padding-top:3px">K</strong></span></span>';
				} else {
					return '';
				}
		}
	},

	/**
	 *
	 * @param {HDSM.component.tree.TreePanel} treeView
	 * @param tdElement
	 * @param {number} rowIndex
	 * @param {number} colIndex
	 * @param {Event} event
	 * @param {HDSM.modelGen.retailforecast.LimitZielItemOTOModel} record
	 */
	onIconColumnClick: function (treeView, tdElement, rowIndex, colIndex, event, record) {
		const me = this,
			view = me.getView(),
			limitZielMark = record.get(HDSM.modelGen.retailforecast.LimitZielItemOTOModel.metadata.limitZielMark.name);

		let spanWithColor = tdElement.getElementsByClassName('fa-stack'),
			childVisible = true;

		if (limitZielMark !== HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name && limitZielMark !== HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.DISTRIKT.name &&
			record.firstChild && record.firstChild.data.limitZielMark === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name) {

			view.setLoading(true);

			setTimeout(function () {
				Ext.suspendLayouts();
				record.eachChild((child) => {
					if (child.data.limitZielMark === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name) {
						if (child.data.visible) {
							child.set('visible', false);
							childVisible = false;
						} else {
							child.set('visible', true);
						}
					}
				});

				if (childVisible) {
					spanWithColor[0].style.color = 'green';
				} else {
					spanWithColor[0].style.color = 'grey';
				}

				Ext.resumeLayouts(true);
				view.setLoading(false);
			}, 50);
		}
	},

	onYearChange: function (component) {
		if (component.hasFocus) {
			this.getViewModel().set('filterData.monat', null);
		}
	}
});