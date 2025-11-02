/**
 * Retail-Forecasting - Erfassung tab controller
 *
 * @author roman.klimes
 * @since 04.05.2020
 */
Ext.define('HDSM.view.retailforecasting.RetailForecastingErfassungTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmRetailForecastingErfassungTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'HDSM.EnumMetadata',
		'HDSM.i18n',
		'HDSM.modelGen.retailforecast.ForecastErfassungITOModel',
		'HDSM.modelGen.retailforecast.ForecastErfassungParamsITOModel',
		'HDSM.modelGen.retailforecast.ForecastItemOTOModel'
	],

	init: function () {
		const me = this,
			vm = me.getViewModel();

		vm.bind('{filterData}', function (filterData) {
			vm.getStore('gesamtStore').setRoot({ visible: false });
			vm.getStore('erfassungStore').setRoot({ visible: false });
			vm.set('filterDataChanged', true);
			vm.set('status', null);
			vm.set('expandedList', []);

			if (filterData.idDistrikt && filterData.year && filterData.idRFStichtag) {
				vm.set('filterAnwendenDisabled', false);
			} else {
				vm.set('filterAnwendenDisabled', true);
			}
		}, this, { deep: true });
	},

	onRender: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel();

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'retailforecasting/readUbersichtFilterData.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type HDSM.retailforecast.ForecastFilterDataOTO */
				const data = result.data;

				if (result.success && data) {
					vm.set('filterData', data);
					vm.set('forecastNeu', data.forecastNeu);
				}
				view.setLoading(false);

				if (data.idDistrikt && data.year && data.idRFStichtag) {
					me.onRefresh();
				}
			})
			.done();
	},

	onRefresh: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			metadata = HDSM.modelGen.retailforecast.ForecastItemOTOModel.metadata,
			nodeTypes = HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants,
			MODELL_SET_COLUMN_INDEX = 1, // next to Ziele
			/** @type HDSM.retailforecast.ForecastFilterDataOTO */
			filterData = vm.get('filterData'),
			/** @type HDSM.retailforecast.ForecastErfassungParamsITO */
			params = BC.utils.RecordUtils.getByTOMetadata(filterData, HDSM.modelGen.retailforecast.ForecastErfassungParamsITOModel.metadata);


		if (!view.down('bcFormPanel').isValid()) {
			// if filter form is not valid, do not request graph data
			return;
		}

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'retailforecasting/readForecastErfassung.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type HDSM.retailforecast.ForecastErfassungOTO */
				const data = result.data;

				if (result.success && data) {
					let gesamtTreePanel = view.lookupReference('gesamtTreePanel'),
						erfassungTreePanel = view.lookupReference('erfassungTreePanel'),
						gesamtHeaderContainer = gesamtTreePanel.normalGrid.getHeaderContainer(),
						erfassungHeaderContainer = erfassungTreePanel.normalGrid.getHeaderContainer(),
						defineParentTotal = (child) => {
							// sets parentTotal on Kanäle nodes as their dealer's total (it is used for automatic recalculation of Anteil Kanäle column)
							if (child.get(metadata.forecastWertNodeTyp.name) === nodeTypes.VERTRIEB_KANAL.name) {
								child.set('parentTotal', child.parentNode.get(metadata.total.name));
							}
							child.eachChild(defineParentTotal);
						};

					if (JSON.stringify(vm.get('modellSetList')) !== JSON.stringify(data.modellSetList)) {
						// in case modelSetList has changed, we have to reconfigure it
						vm.set('modellSetList', data.modellSetList);

						gesamtHeaderContainer.remove(gesamtHeaderContainer.queryById(vm.get('gesamtModellSetColumnId')));
						vm.set('gesamtModellSetColumnId', gesamtHeaderContainer.insert(MODELL_SET_COLUMN_INDEX, me.createModellSetsColumn(data.modellSetList)).getId());
						gesamtTreePanel.reconfigure();
						gesamtTreePanel.getView().refresh();

						erfassungHeaderContainer.remove(erfassungHeaderContainer.queryById(vm.get('erfassungModellSetColumnId')));
						vm.set('erfassungModellSetColumnId', erfassungHeaderContainer.insert(MODELL_SET_COLUMN_INDEX, me.createModellSetsColumn(data.modellSetList)).getId());
						erfassungTreePanel.reconfigure();
						erfassungTreePanel.getView().refresh();
					}

					vm.getStore('districtStore').reload();

					vm.set('rflimitItemList', data.rflimitItemList);

					vm.set('forecastNeu', null);

					vm.set('regionName', data.regionName);
					vm.set('filterDataChanged', false);
					vm.set('status', data.dataDistrikt.status.text + ' ' + (data.dataDistrikt.statusText ? data.dataDistrikt.statusText : ''));

					me.flattenModellSetWertValues([data.dataDistrikt], true);
					me.flattenModellSetWertValues(data.dataHaendlerItemList, false);

					vm.getStore('gesamtStore').setRoot({ children: [data.dataDistrikt], expanded: true });
					vm.getStore('gesamtStore').setRootVisible(false);
					vm.getStore('gesamtStore').getRoot().eachChild(defineParentTotal);
					vm.getStore('erfassungStore').setRoot({ children: data.dataHaendlerItemList, expanded: true });
					vm.getStore('erfassungStore').setRootVisible(false);
					vm.getStore('erfassungStore').getRoot().eachChild(defineParentTotal);

					vm.set('forecastAbgabeDLVPermission', data.forecastAbgabeDLV);
					vm.set('forecastAbgabeRLPermission', data.forecastAbgabeRL);
					vm.set('forecastZurueckDLVPermission', data.forecastZurueckDLV);
					vm.set('forecastZurueckRLPermission', data.forecastZurueckRL);
					vm.set('forecastAbschliessenPermission', data.forecastAbschliessen);
					vm.set('forecastBearbeitenPermission', data.forecastBearbeiten);
					vm.set('forecastNewPermission', data.forecastNeu);
				}
				view.setLoading(false);
			})
			.done();
	},

	/**
	 * @param {HDSM.retailforecast.ForecastModellSetOTO[]} modellSetList
	 * @returns {Ext.Component|Object|Ext.Component[]|Object[]} modellSetColumns
	 */
	createModellSetsColumn: function (modellSetList) {
		const getCol = function (config) {
			config.sortable = false;
			config.style = 'text-align: center; background:#f6f3f2; white-space:normal;';
			config.align = 'center';
			config.cls = 'hdsm-forecastingColumn hdsm-dynamicColumn';
			config.width = config.width || 50;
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
						keyNavEnabled: false,
						fieldStyle: 'text-align:center;',
						minValue: 0,
						listeners: {
							specialkey: 'onSpecialKey'
						}
					},
					renderer: 'onModellSetRender'
				})
			)
		}

		return {
			text: HDSM.i18n.text.MODELLSET,
			columns: modellSetColumns
		}
	},

	/**
	 * @param {HDSM.retailforecast.ForecastItemOTO[]} data
	 * @param {Boolean} isDistrikt
	 * @param {Integer} idHaendler
	 */
	flattenModellSetWertValues: function (data, isDistrikt, idHaendler = null) {
		let rflimitItemList = this.getViewModel().get('rflimitItemList'),
			expandedList = this.getViewModel().get('expandedList');
		for (let i = 0; i < data.length; i++) {
			if (data[i].modellSetWertValues) {
				for (let item in data[i].modellSetWertValues) {
					if (!Ext.isEmpty(item)) {
						data[i][item] = data[i].modellSetWertValues[item].wert;

						// filling list for checking limits
						if (data[i].forecastWertNodeTyp === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name && !isDistrikt) {
							for (let j = 0; j < rflimitItemList.length; j++) {
								if (data[i].idItem === rflimitItemList[j].idVertriebKanal && rflimitItemList[j].idModellSet.toString() === item && data[i].modellSetWertValues[item].wert) {

									if (!rflimitItemList[j].wertList) {
										rflimitItemList[j].wertList = [];
									}
									rflimitItemList[j].wertList.push({
										idHaendler: idHaendler,
										wert: data[i].modellSetWertValues[item].wert
									});
								}
							}
						}
					}
				}
			}

			if (expandedList.length > 0 && data[i].forecastWertNodeTyp !== HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name) {
				for (let item in expandedList) {
					if (data[i].idItem === expandedList[item]) {
						data[i].expanded = true;
					}
				}
			}

			if (data[i].children && data[i].forecastWertNodeTyp === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.HAENDLER.name) {
				this.flattenModellSetWertValues(data[i].children, isDistrikt, data[i].idItem);
			} else if (data[i].children) {
				this.flattenModellSetWertValues(data[i].children, isDistrikt);
			}
		}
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
					let expandedList = [],
						erfassungStore = vm.getStore('erfassungStore'),
						gesamtStore = vm.getStore('gesamtStore');

					erfassungStore.getRoot().eachChild((child) => {
						if (child.data.expanded) {
							expandedList[child.data.idItem] = child.data.idItem;
						}
					});
					gesamtStore.getRoot().eachChild((child) => {
						if (child.data.expanded) {
							expandedList[child.data.idItem] = child.data.idItem;
						}
					});

					vm.set('expandedList', expandedList);
					me.onRefresh();
				}
			}
		});
	},

	onSave: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			erfassungStore = vm.getStore('erfassungStore'),
			gesamtStore = vm.getStore('gesamtStore'),
			/** @type HDSM.retailforecast.ForecastFilterDataOTO */
			filterData = vm.get('filterData'),
			/** @type HDSM.retailforecast.ForecastErfassungITO */
			params = BC.utils.RecordUtils.getByTOMetadata(filterData, HDSM.modelGen.retailforecast.ForecastErfassungITOModel.metadata);
		/** @type HDSM.retailforecast.ForecastErfassungItemITO[] */
		let forecastErfassungItemList = [];

		view.setLoading(true);

		erfassungStore.getRoot().eachChild((child) => {
			me.resolveNode(child, forecastErfassungItemList);
		});

		params.forecastErfassungItemList = forecastErfassungItemList;

		BC.utils.RequestUtils
			.ajax({
				url: 'retailforecasting/updateForecastErfassung.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.view);

					let expandedList = [];

					erfassungStore.getRoot().eachChild((child) => {
						if (child.data.expanded) {
							expandedList[child.data.idItem] = child.data.idItem;
						}
					});
					gesamtStore.getRoot().eachChild((child) => {
						if (child.data.expanded) {
							expandedList[child.data.idItem] = child.data.idItem;
						}
					});

					vm.set('expandedList', expandedList);
					me.onRefresh();
				} else {
					view.setLoading(false);
				}
			})
			.done();
	},

	/**
	 * Solves modified nodes
	 *
	 * @param {Ext.data.TreeModel} node
	 * @param {HDSM.retailforecast.ForecastErfassungItemITO[]} forecastErfassungItemList
	 */
	resolveNode: function (node, forecastErfassungItemList) {
		const me = this,
			/** @type HDSM.retailforecast.ForecastItemOTO */
			data = node.getData();

		if (node.dirty && data.forecastWertNodeTyp === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name) {
			/** @type HDSM.retailforecast.ForecastErfassungItemITO */
			let forecastErfassungItem = {
				idVertriebKanal: data.idItem,
				idHaendler: node.parentNode.get(HDSM.modelGen.retailforecast.ForecastItemOTOModel.metadata.idItem.name),
				modelSetList: []
			};

			for (let item in data.modellSetWertValues) {
				if (node.modified.hasOwnProperty(item)) {
					forecastErfassungItem.modelSetList.push({
						idModellSet: data.modellSetWertValues[item].idModellSet,
						wert: data[item]
					});
				}
			}

			forecastErfassungItemList.push(forecastErfassungItem);
		}
		node.eachChild((child) => {
			me.resolveNode(child, forecastErfassungItemList);
		});
	},

	onGesamtResize: function (component, width, height) {
		this.getViewModel().set('gesamtHeight', height);
	},

	/**
	 * @param {Ext.grid.plugin.CellEditing} editor
	 * @param {Object} context
	 */
	onBeforeHrEdit: function (editor, context) {
		const vm = this.getViewModel(),
			selectionModel = context.grid.getSelectionModel(),
			/** @type HDSM.retailforecast.ForecastItemOTO */
			data = context.record.getData();

		if (!selectionModel.getPosition().isEqual(context)) { // tab key was pressed (not sure)
			this.tabPressed = true; // to avoid select event on cell model
			selectionModel.setPosition(context);
		}

		this.getView().lookupReference('erfassungTreePanel').getView().refresh();

		return vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.edit && data.modellSetWertValues[context.field].isAvailableForVetriebKanal;
	},

	/**
	 * @param {Ext.grid.plugin.CellEditing} editor
	 * @param {Object} context
	 */
	onHrEdit: function (editor, context) {
		const diff = context.value - context.originalValue,
			nullSet = context.value === null,
			nodeTypes = HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants,
			metadata = HDSM.modelGen.retailforecast.ForecastItemOTOModel.metadata;
		let rec = context.record,
			parent = context.record.parentNode,
			rflimitItemList = this.getViewModel().get('rflimitItemList');

		// filling list for checking limits
		for (let item in rflimitItemList) {
			if (rflimitItemList[item].idModellSet.toString() === context.field && rflimitItemList[item].idVertriebKanal === rec.data.idItem) {
				if (rflimitItemList[item].wertList) {
					let itemFound = false;
					for (let i in rflimitItemList[item].wertList) {
						if (rflimitItemList[item].wertList[i].idHaendler === parent.get(metadata.idItem.name)) {
							rflimitItemList[item].wertList[i].wert = context.value;
							itemFound = true;
						}
					}
					if (!itemFound) {
						rflimitItemList[item].wertList.push({
							idHaendler: parent.get(metadata.idItem.name),
							wert: context.value
						});
					}
				} else {
					rflimitItemList[item].wertList = [];
					rflimitItemList[item].wertList.push({
						idHaendler: parent.get(metadata.idItem.name),
						wert: context.value
					});
				}
				this.getViewModel().set('rflimitItemList', null);
				this.getViewModel().notify();
				this.getViewModel().set('rflimitItemList', rflimitItemList);
			}
		}

		if (diff) {
			rec.set(metadata.total.name, rec.get(metadata.total.name) + diff);
			rec.set(metadata.veraenderungFCVorigVsFCAktuell.name, rec.get(metadata.total.name) - rec.get(metadata.totalFCVorig.name));
			while (!parent.isRoot()) {
				let result = parent.get(context.field) + diff,
					setNullInsteadOfZero = nullSet && result === 0;
				parent.set(context.field, setNullInsteadOfZero ? null : result);
				parent.set(metadata.total.name, parent.get(metadata.total.name) + diff);
				parent.set(metadata.veraenderungFCVorigVsFCAktuell.name, parent.get(metadata.total.name) - parent.get(metadata.totalFCVorig.name));
				if (parent.get(metadata.forecastWertNodeTyp.name) === nodeTypes.HAENDLER.name) {
					parent.eachChild((child) => {
						child.set('parentTotal', parent.get(metadata.total.name));
					});
				}
				parent = parent.parentNode;
			}
			this.resolveGesamt(context.field, diff, rec.get(metadata.idItem.name), nullSet, metadata, nodeTypes);
		}

		this.getView().lookupReference('erfassungTreePanel').getView().refresh();
	},

	resolveGesamt: function (field, diff, idItem, nullSet, metadata, nodeTypes) {
		const me = this,
			vm = me.getViewModel(),
			gesamtStore = vm.getStore('gesamtStore');

		let gesamtNode = gesamtStore.getRoot().findChildBy(function (child) {
				/** @type HDSM.retailforecast.ForecastItemOTO */
				let data = child.getData();
				return data.forecastWertNodeTyp === nodeTypes.VERTRIEB_KANAL.name && data.idItem === idItem;
			}, null, true),
			parent = gesamtNode.parentNode,
			result = gesamtNode.get(field) + diff,
			setNullInsteadOfZero = nullSet && result === 0;

		gesamtNode.set(field, setNullInsteadOfZero ? null : result);
		gesamtNode.set(metadata.total.name, gesamtNode.get(metadata.total.name) + diff);
		gesamtNode.set(metadata.veraenderungFCVorigVsFCAktuell.name, gesamtNode.get(metadata.total.name) - gesamtNode.get(metadata.totalFCVorig.name));
		while (!parent.isRoot()) {
			let result = parent.get(field) + diff,
				setNullInsteadOfZero = nullSet && result === 0;
			parent.set(field, setNullInsteadOfZero ? null : result);
			parent.set(metadata.total.name, parent.get(metadata.total.name) + diff);
			parent.set(metadata.veraenderungFCVorigVsFCAktuell.name, parent.get(metadata.total.name) - parent.get(metadata.totalFCVorig.name));
			if (parent.get(metadata.forecastWertNodeTyp.name) === nodeTypes.DISTRIKT.name) {
				parent.eachChild((child) => {
					child.set('parentTotal', parent.get(metadata.total.name));
				});
			}
			parent = parent.parentNode;
		}
	},

	onModellSetRender: function (value, metadata, record) {
		const nodeTypes = HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants,
			rflimitItemList = this.getViewModel().get('rflimitItemList'),
			/** @type HDSM.retailforecast.ForecastItemOTO */
			data = record.getData();

		if (data.modellSetWertValues && data.modellSetWertValues[metadata.column.dataIndex].isAvailableForVetriebKanal) {
			metadata.tdCls = 'rf-erfassung-editable-cell';
		}

		if (data.forecastWertNodeTyp === nodeTypes.DISTRIKT.name || data.forecastWertNodeTyp === nodeTypes.HAENDLER.name) {
			let istValue = data.modellSetWertValues && data.modellSetWertValues[metadata.column.dataIndex].retailIst;
			metadata.tdAttr = `data-qtip="Aktuell ${istValue} Retails (IST)"`;
			if (istValue > value) {
				metadata.tdCls = 'forecasting-red-cell';
			}
		} else if (data.forecastWertNodeTyp === nodeTypes.VERTRIEB_KANAL.name) {
			let valueExceeded = 0,
				tooltip = null,
				tmpTooltip = null;

			// controlling, if sum of fields does not exceed limit
			let sum = 0;
			for (let item in rflimitItemList) {
				if (rflimitItemList[item].idModellSet.toString() === metadata.column.dataIndex && rflimitItemList[item].idVertriebKanal === data.idItem && rflimitItemList[item].wertList && value) {
					sum = rflimitItemList[item].diffHaendlerForecast ? rflimitItemList[item].diffHaendlerForecast : 0;
					for (let i in rflimitItemList[item].wertList) {
						sum += rflimitItemList[item].wertList[i].wert;
					}
					valueExceeded = rflimitItemList[item].wert;
					if (rflimitItemList[item].wert < sum) {
						switch (rflimitItemList[item].geoTyp.id) {
							case HDSM.EnumMetadata.retailforecast.ForecastGeoTyp.constants.HAENDLERNETZ_GESAMT.name:
								tmpTooltip = `Der Wert ${sum} überschreitet das Limit des gesamten Händlernetz (${valueExceeded})`;
								break;
							case HDSM.EnumMetadata.retailforecast.ForecastGeoTyp.constants.REGION.name:
								tmpTooltip = `Der Wert ${sum} überschreitet das Limit der Region (${valueExceeded})`;
								break;
							case HDSM.EnumMetadata.retailforecast.ForecastGeoTyp.constants.DISTRIKT.name:
								tmpTooltip = `Der Wert ${sum} überschreitet das Limit des Distriktes (${valueExceeded})`;
								break;
						}
					}
					if (tooltip && tmpTooltip) {
						tooltip += '</br>' + tmpTooltip;
						tmpTooltip = null;
					} else if (tmpTooltip) {
						tooltip = tmpTooltip;
						tmpTooltip = null;
					}
				}
			}
			if (tooltip) {
				metadata.tdAttr = `data-qtip="${tooltip}"`;
				metadata.tdCls = 'forecasting-red-cell rf-erfassung-editable-cell';
			} else {
				metadata.tdAttr = `data-qtip=""`;
			}
		}
		return value;
	},

	// rendering red label over name, if some limit is exceeded
	limitZielRender: function (value, metadata, record) {
		let me = this,
			vm = me.getViewModel(),
			data = record.data,
			rflimitItemList = this.getViewModel().get('rflimitItemList');
		metadata.tdAttr = `data-qtip=""`;
		metadata.tdCls = ''

		if (vm.get('selectedRecordId') && vm.get('selectedRecordId') === record.id) {
			metadata.tdCls = 'forecasting-yellow-cell';
		}

		if (data.forecastWertNodeTyp === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.HAENDLER.name && rflimitItemList.length) {
			for (let i in rflimitItemList) {
				if (rflimitItemList[i].wertList) {
					let sum = null;
					for (let item in rflimitItemList[i].wertList) {
						if (rflimitItemList[i].wertList[item].wert && !sum) {
							sum = rflimitItemList[i].diffHaendlerForecast ? rflimitItemList[i].diffHaendlerForecast : 0;
						}
						sum += rflimitItemList[i].wertList[item].wert;

						if (rflimitItemList[i].wertList[item].idHaendler === data.idItem && rflimitItemList[i].wertList[item].wert && rflimitItemList[i].wert < sum) {
							metadata.tdAttr = `data-qtip="Limits überschritten"`;
							metadata.tdCls = 'forecasting-red-cell';
						}
					}
				}
			}
		} else if (data.forecastWertNodeTyp === HDSM.EnumMetadata.retailforecast.ForecastWertNodeTyp.constants.VERTRIEB_KANAL.name && data.tooltip) {
			metadata.tdAttr = `data-qtip="` + data.tooltip + `"`;
		}
		return value;
	},

	onSpecialKey: function (field, e) {
		const selectionModel = field.up().editingPlugin.grid.getSelectionModel(),
			position = selectionModel.getPosition();

		switch (e.keyCode) {
			case e.UP:
				selectionModel.select({
					row: position.rowIdx - 1,
					column: position.colIdx
				});
				break;
			case e.DOWN:
				selectionModel.select({
					row: position.rowIdx + 1,
					column: position.colIdx
				});
				break;
			case e.LEFT:
				selectionModel.select({
					row: position.rowIdx,
					column: position.colIdx - 1
				});
				break;
			case e.RIGHT:
				selectionModel.select({
					row: position.rowIdx,
					column: position.colIdx + 1
				});
				break;
		}
	},

	onSelect: function (cell, record) {
		if (this.tabPressed) {
			this.tabPressed = undefined;
			return;
		}

		const vm = this.getViewModel(),
			data = record.getData(),
			dataIndex = cell.getPosition().column.dataIndex,
			cellObjectValue = data.modellSetWertValues[dataIndex];

		if (vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.edit && cellObjectValue && cellObjectValue.isAvailableForVetriebKanal) {
			if (Ext.isIE) {
				// There is some trouble in IE - in case you move from a cell where already some value is the focus is lost and arrow navigation is not possible anymore
				// It is strange but setTimeout with 0 miliseconds solves the problem
				setTimeout(function () {
					cell.view.grid.findPlugin('bcCellEditingPlugin').startEditByPosition(cell.getPosition());
				}, 0);
			} else {
				cell.view.grid.findPlugin('bcCellEditingPlugin').startEditByPosition(cell.getPosition());
			}
		} else {
			cell.view.grid.setFocused(cell.getPosition());
		}

		if (!cell.nextSelection.column.cls.includes("hdsm-dynamicColumn")) {
			this.getView().lookupReference('erfassungTreePanel').getView().refresh();
		}
	},

	onBeforeSelect: function (cell, record) {
		const vm = this.getViewModel();

		let gesamtTreePanel = this.getView().lookupReference('gesamtTreePanel'),
			columns = gesamtTreePanel.getColumns(),
			dataIndex = cell.nextSelection.column.dataIndex;

		vm.set('selectedRecordId', record.id);

		columns.forEach(function (column) {
			if (column.dataIndex === dataIndex){
				column.addCls('forecasting-yellow-cell');
			} else {
				column.removeCls('forecasting-yellow-cell');
			}
		});
	},


	onFcAbschliessenConfirmShow: function (button) {
		const dlg = this.view.getFcAbschliessenConfirm();
		dlg.show();
	},

	onFcAbschliessenConfirmClose: function (button) {
		button.up('bcDialogWindow').hide();
		this.onRefresh();
	},

	onNeuerForecast: function (button) {
		const dlg = this.view.getFcAbschliessen();
		this.getViewModel().set('refreshAfterNeuerForecast', false);
		dlg.show();
	},

	onFcAbschliessenConfirmOK: function (button) {
		const me = this,
			vm = me.getViewModel(),
			/** @type HDSM.retailforecast.ForecastFilterDataOTO */
			filterData = vm.get('filterData');
		button.up('bcDialogWindow').hide();

		const params = {
			stichTagId: filterData.idRFStichtag
		};

		BC.utils.RequestUtils
			.ajax({
				url: `retailforecasting/abschliessenAll.json`,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {

					Ext.Msg.confirm(HDSM.i18n.text.NEW_FORECAST_TITLE, HDSM.i18n.text.NEW_FORECAST_CONFIRM_DIALOG_TEXT, function (choice) {
						if (choice === 'yes') {
							const dlg = me.view.getFcAbschliessen();
							vm.set('refreshAfterNeuerForecast', true);
							dlg.show();
						} else {
							me.onRefresh();
						}
					});
				}
			})
			.done();
	},

	onFcAbschliessenDialogSave: function (button) {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			dlg = this.view.getFcAbschliessen();

		let finalDatum = vm.get('fcAbschliessen.datumGeplant'),
			timePart = vm.get('fcAbschliessen.timeGeplant');

		finalDatum.setHours(timePart.getHours());
		finalDatum.setMinutes(timePart.getMinutes());


		/** @type HDSM.retailforecast.CreateStichtagITOModel **/
		const paramsCreateStichtag = { datumGeplant: finalDatum };

		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				method: "POST",
				url: `retailforecasting/createStichtag.json`,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(paramsCreateStichtag)
			})
			.then(function (result) {
				if (result.success) {
					vm.getStore('monatStichtagStore').reload().then(function () {
						dlg.hide();
						me.onRender()
					});
				}
				dlg.setLoading(false);
			})
			.done();
	},

	onFcAbschliessenDialogCancel: function (button) {
		button.up('bcDialogWindow').hide();
		if (this.getViewModel().get('refreshAfterNeuerForecast') === true) {
			this.onRefresh();
		}
	},

	onAbgabeDLV: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			dlg = view.getAbgebenDLVDialog();

		let distriktName = vm.getStore('districtStore').getById(vm.get('filterData.idDistrikt'));
		vm.set('ditriktName', distriktName.data.text);
		dlg.show();
	},

	onAbgebenDLVDialogSave: function (button) {
		const me = this,
			vm = me.getViewModel(),
			view = me.getView(),
			dlg = button.up('bcDialogWindow'),
			/** @type HDSM.retailforecast.ForecastFilterDataOTO */
			data = vm.get('filterData'),

			/** @type HDSM.retailforecast.ForecastChangeStatusParamsITO */
			params = {};

		params.idRFStichtag = data.idRFStichtag;
		params.idDistrikt = data.idDistrikt;

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: `retailforecasting/abgabeDLV.json`,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				view.setLoading(false);
				dlg.hide();
				me.onRefresh();
			})
			.done();
	},

	onAbgebenDLVDialogCancel: function (button) {
		button.up('bcDialogWindow').hide();
	},

	onZuruckDLV: function () {
		const me = this,
			vm = me.getViewModel(),
			view = me.getView(),
			/** @type HDSM.retailforecast.ForecastFilterDataOTO */
			data = vm.get('filterData'),

			/** @type HDSM.retailforecast.ForecastChangeStatusParamsITO */
			params = {};

		params.idRFStichtag = data.idRFStichtag;
		params.idDistrikt = data.idDistrikt;

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: `retailforecasting/zurueckDLV.json`,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				view.setLoading(false);
				me.onRefresh();
			})
			.done();
	},

	onAbgabeRLDistrikt: function () {
		const me = this,
			view = me.getView(),
			dlg = view.getAbgebenRLDistrictDialog();
		dlg.show();
	},

	onAbgebenRLDistriktDialogSave: function (button) {
		const me = this,
			vm = me.getViewModel(),
			view = me.getView(),
			dlg = button.up('bcDialogWindow'),
			/** @type HDSM.retailforecast.ForecastFilterDataOTO */
			data = vm.get('filterData');

		/** @type HDSM.retailforecast.ForecastChangeStatusParamsITO */
		const params = {};

		params.idRFStichtag = data.idRFStichtag;
		params.idDistrikt = data.idDistrikt;

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: `retailforecasting/abgabeRL.json`,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				view.setLoading(false);
				dlg.hide();
				me.onRefresh();
			})
			.done();
	},

	onAbgebenRLDistriktDialogCancel: function (button) {
		button.up('bcDialogWindow').hide();
	},

	onAbgabeRLRegion: function () {
		const me = this,
			view = me.getView(),
			dlg = view.getAbgebenRLRegionDialog();
		dlg.show();
	},

	onAbgebenRLRegionDialogSave: function (button) {
		const me = this,
			vm = me.getViewModel(),
			view = me.getView(),
			dlg = button.up('bcDialogWindow'),
			/** @type HDSM.retailforecast.ForecastFilterDataOTO */
			data = vm.get('filterData'),

			/** @type HDSM.retailforecast.ForecastChangeStatusParamsITO */
			params = {};

		params.idRFStichtag = data.idRFStichtag;
		params.idDistrikt = data.idDistrikt;

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: `retailforecasting/abgabeRLRegion.json`,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				view.setLoading(false);
				dlg.hide();
				me.onRefresh();
			})
			.done();
	},

	onAbgebenRLRegionDialogCancel: function (button) {
		button.up('bcDialogWindow').hide();
	},

	onZuruckRL: function () {
		const me = this,
			vm = me.getViewModel(),
			view = me.getView(),
			/** @type HDSM.retailforecast.ForecastFilterDataOTO */
			data = vm.get('filterData'),
			/** @type HDSM.retailforecast.ForecastChangeStatusParamsITO */
			params = {};

		params.idRFStichtag = data.idRFStichtag;
		params.idDistrikt = data.idDistrikt;

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: `retailforecasting/zurueckRL.json`,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				view.setLoading(false);
				me.onRefresh();
			})
			.done();
	},

	onExportClick: function () {
		let me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			/** @type HDSM.retailforecast.ForecastFilterDataOTO */
			filterData = vm.get('filterData'),
			params = {};

		params.stichTagId = filterData.idRFStichtag;
		params.distrikt = filterData.idDistrikt;

		const requestConfig = {};
		BC.utils.ResourceUtils.generateAndDownloadDocument({
			renderTo: view.getEl(),
			tContext: vm.get('tContext'),
			requestConfig:
				Ext.Object.merge({
					url: `retailforecasting/readErfassungReport.json`,
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					method: 'GET'
				}, requestConfig)
		}, true);
	},

	onYearChange: function (component) {
		if (component.hasFocus) {
			this.getViewModel().set('filterData.idRFStichtag', null);
			this.getViewModel().set('filterData.idDistrikt', null);
		}
	}
});
