/**
 * Authorization controller
 *
 * @author bretislav.kindl
 * @since 12.10.2021
 */
Ext.define('PSAFS.view.protocol.authorization.AuthorizationBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsAuthorizationBrowseTabController',

	requires: [
		'BC.component.form.NumberField',
		'BC.component.grid.FilterNumberField',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'BC.utils.GridUtils',
		'BC.utils.MessageUtils',
		'BC.utils.NumberUtils',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'Ext.grid.column.Number',
		'Ext.util.Format',
		'PSAFS.i18n',
		'PSAFS.modelGen.common.BigDecimalCellValueOTOModel',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterITOModel',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel',
		'PSAFS.view.protocol.authorization.AuthorizationRestrictionDialog',
		'PSAFS.view.protocol.authorization.ImportAuthorizationDialog'
	],

	/**
	 * @private
	 * @returns {PSAFS.protocol.authorization.ProtocolAuthorizationDataOTO}
	 */
	getProtocolAuthorizationData: function () {
		return this.getViewModel().get('protocolAuthorizationData');
	},

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			recalculateButton = me.lookupReference('recalculateButton'),
			documentButtonsContainer = me.lookupReference('documentButtonsContainer'),
			protocolAuthorizationType = vm.get('protocolAuthorizationType'),
			protocolAuthorizationId = vm.get('protocolAuthorizationId');
		let params = {};

		params.protocolAuthorizationId = protocolAuthorizationId;
		params.protocolAuthorizationType = protocolAuthorizationType;

		if (protocolAuthorizationId) {
			params.filter = null;
		} else {
			params.filter = me.createProtocolAuthorizationFilterITO();
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'authorization/readProtocolAuthorizationData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.authorization.ProtocolAuthorizationDataOTO} data */
				const data = result.data;

				if (result.success && data) {
					recalculateButton.setHidden(true);
					documentButtonsContainer.setHidden(false);
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('protocolAuthorizationData', data);
						vm.notify();
						if (me.checkFilterValidity()) {
							me.processBrowseGrid();
						}
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			me = this,
			/** @type {PSAFS.protocol.authorization.ProtocolAuthorizationCarModelBrowseViewOTO} */
			d = data.data,
			protocolAuthorizationRestrictionId = vm.get('protocolAuthorizationRestrictionId');

		vm.set(PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationCarModelBrowseViewOTOModel.metadata.protocolAuthorizationCarModelListExportPermissionLevel.name, d.protocolAuthorizationCarModelListExportPermissionLevel);

		let discountValueMap;
		for (let i = 0; i < d.data.length; i++) {
			discountValueMap = d.data[i].restrictionValueMap
			for (let fName in discountValueMap) {
				if (discountValueMap.hasOwnProperty(fName)) {
					d.data[i][fName] = d.data[i].restrictionValueMap[fName];
				}
			}
		}

		if (protocolAuthorizationRestrictionId) {
			me.findProtocolAuthorizationRestriction(protocolAuthorizationRestrictionId, store);
		}
	},

	findProtocolAuthorizationRestriction: function (protocolAuthorizationRestrictionId, store) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		let params = {};

		params.protocolAuthorizationRestrictionId = protocolAuthorizationRestrictionId;
		params.page = store.currentPage;
		params.startIndex = 0;
		params.recordCount = store.getPageSize();
		params.sort = BC.utils.GridUtils.filter.encodeSorters(store.getSorters().items);
		if (!Ext.isEmpty(store.getFilters().items)) {
			params.fields = BC.utils.GridUtils.filter.encodeFilterCriteria(store.getFilters().items);

		}
		params.filter = me.createProtocolAuthorizationFilterITO();

		BC.utils.RequestUtils
			.ajax({
				url: 'authorization/findProtocolAuthorizationRestriction.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.authorization.ProtocolAuthorizationRestrictionSearchResultOTO} data */
				const data = result.data;

				if (result.success && data) {
					if (data.recordPositionInResultSet.isRecordFound) {
						if (data.recordPositionInResultSet.page !== store.currentPage) {
							store.loadPage(data.recordPositionInResultSet.page);
							return;
						}
						let item = store.getData().items[data.recordPositionInResultSet.rowIndex];
						if (item.get('protocolAuthorizationCarModelId') === data.recordPositionInResultSet.recordId) {
							vm.set('selectedRecord', item);
							const dialogData = {
								protocolAuthorizationRestrictionId: data.protocolAuthorizationRestrictionId
							};
							const dlg = v.add({
								xtype: 'psafsAuthorizationRestrictionDialog',
								viewModel: {
									data: {
										dialogData: dialogData,
										protocolAuthorizationType: vm.get('protocolAuthorizationType')
									}
								}
							});
							dlg.show();
						}
					}
				}
			})
			.done();
	},

	/**
	 * Note: Values of date-Fields are converted into string
	 * @returns {PSAFS.protocol.authorization.ProtocolAuthorizationFilterITO}
	 */
	createProtocolAuthorizationFilterITO: function () {
		const me = this,
			vm = me.getViewModel();
		/** @type {PSAFS.protocol.authorization.ProtocolAuthorizationFilterITO} */
		let r = null;
		if (!Ext.isEmpty(vm.get('protocolAuthorizationData'))) {
			r = BC.utils.RecordUtils.getByTOMetadata(vm.get('protocolAuthorizationData.protocolAuthorizationFilter'), PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterITOModel.metadata);
			if (Ext.isDate(r.protocolBaseConditionReferenceDate)) {
				r.protocolBaseConditionReferenceDate = Ext.Date.dateFormat(r.protocolBaseConditionReferenceDate, BC.utils.DateUtils.formats.SERVER);
			}
		}
		return r;
	},

	onMandantChange: function (cmp) {
		if (!cmp.hasFocus) {
			return;
		}
		const vm = this.getViewModel(),
			v = this.getView();
		vm.notify();
		const discountTypeStore = this.getViewModel().getStore('discountTypeStore'),
			discountTypeCombo = v.lookupReference('discountTypeCombo');
		if (discountTypeStore) {
			discountTypeCombo.reset();
			discountTypeStore.reload({
				callback: function () {
					if (!discountTypeStore.findRecord('id', BC.utils.RecordUtils.idOf(vm.get('protocolAuthorizationData.protocolAuthorizationFilter').discountType))) {
						vm.set('protocolAuthorizationData.protocolAuthorizationFilter.discountType', null);
					}
				}
			});
		}
		this.activateRecalculateButton(cmp);
	},

	onMarketChange: function (cmp) {
		if (!cmp.hasFocus) {
			return;
		}
		if (this.getViewModel().getStore('mandantStore')) {
			this.getViewModel().getStore('mandantStore').reload();
		}
		this.activateRecalculateButton(cmp);
	},

	checkFilterValidity: function () {
		const me = this,
			filterFormContainer = me.lookupReference('filterFormContainer');
		let isValid = true;
		filterFormContainer.items.items.every((container) => {
			container.items.items.every((item) => {
				if (item.isXType('field')) {
					if (!item.isValid()) {
						isValid = false;
						return false;
					}
				}
				return true;
			})
			return isValid;
		});
		/** @type {PSAFS.protocol.authorization.ProtocolAuthorizationFilterOTO} */
		let filter = this.getViewModel().get('protocolAuthorizationData.protocolAuthorizationFilter');
		if (filter.protocolBaseConditionFilterActive && !filter.protocolBaseConditionReferenceDate) {
			isValid = false;
		}

		return isValid
	},

	processBrowseGrid: function () {
		const me = this,
			vm = me.getViewModel();
		vm.set('filterITO', me.createProtocolAuthorizationFilterITO());
		vm.notify();  //PDA: it must be here otherwise each second opening of the authorization grid tab -> fails
		vm.set('gridConfig', {
			gridConfigCode: PSAFS.EnumMetadata.grid.ProtocolAuthorizationCarModelGridViewType.constants.DEFAULT.name
		});
		vm.set('gridHidden', false);
	},

	onFilter: function () {
		const me = this;

		if (me.checkFilterValidity()) {
			me.onRefresh();
		} else {
			BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTabController.dialog.warning.EMPTY_MANDATORY_FIELDS);
		}
	},

	onProtocolLevelChange: function (cmp, newValue) {
		if (!cmp.hasFocus) {
			return;
		}
		const me = this,
			vm = me.getViewModel();
		if (newValue !== PSAFS.EnumMetadata.protocol.authorization.ProtocolAuthorizationProtocolLevel.constants.ALL.name) {
			vm.set('protocolAuthorizationData.protocolAuthorizationFilter.unusedPromoCodesIncluded', false);
		}
		me.activateRecalculateButton(cmp);
	},

	activateRecalculateButton: function (cmp) {
		if (!cmp.hasFocus) {
			return;
		}
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			recalculateButton = me.lookupReference('recalculateButton'),
			documentButtonsContainer = me.lookupReference('documentButtonsContainer');
		v.setLoading(true);
		recalculateButton.setHidden(false);
		documentButtonsContainer.setHidden(true);
		vm.set('gridHidden', true);

		let params = {
			filter: me.createProtocolAuthorizationFilterITO()
		};

		if (cmp.name === PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.exportType.name) {
			params.filter[cmp.name] = cmp.inputValue;
		} else {
			params.filter[cmp.name] = cmp.getValue();
		}

		if (!Ext.isEmpty(params.filter[PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.protocolBaseConditionReferenceDate.name])) {
			params.filter[PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.protocolBaseConditionReferenceDate.name] = BC.utils.DateUtils.formatDate(params.filter[PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationFilterOTOModel.metadata.protocolBaseConditionReferenceDate.name], BC.utils.DateUtils.formats.SERVER);
		}

		BC.utils.RequestUtils
			.ajax({
				url: 'authorization/readProtocolAuthorizationFilter.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.authorization.ProtocolAuthorizationFilterOTO} data */
				const data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.getStore('gridStore').removeAll();
						vm.set('protocolAuthorizationData.protocolAuthorizationFilter', data);
						vm.notify();
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onExportButton: function () {
		let me = this,
			vm = me.getViewModel();
		if (me.checkFilterValidity()) {
			let params = {};
			params.filter = me.createProtocolAuthorizationFilterITO();
			if (params.filter.exportType === PSAFS.EnumMetadata.protocol.authorization.ProtocolAuthorizationExportType.constants.FILTERED.name){
				const lastOptions = vm.getStore('gridStore').lastOptions;
				if (lastOptions) {
					params.simpleCriteria = BC.utils.GridUtils.filter.encodeFilterCriteria(vm.getStore('gridStore').lastOptions.filters);
					params.sort = BC.utils.GridUtils.filter.encodeSorters(lastOptions.sorters);
				}
			}
			BC.utils.ResourceUtils.generateAndDownloadFile({
				tContext: vm.get('tContext'),
				requestConfig: {
					url: 'authorization/readProtocolAuthorizationDataExportAsyncProcess.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				}
			}, true);
		} else {
			BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTabController.dialog.warning.EMPTY_MANDATORY_FIELDS);
		}
	},

	onImportButton: function () {
		const me = this,
			v = me.getView();
		this.getViewModel().set('importDocumentId', null);
		let dlg = v.add({ xtype: 'psafsImportAuthorizationDialog' });
		dlg.show();
	},

	processCellValue: function (value, discountValueType) {
		const me = this,
			vm = me.getViewModel(),
			currency = vm.get('protocolAuthorizationData.protocolAuthorizationFilter.currencySymbol');
		if (currency && discountValueType === PSAFS.EnumMetadata.protocol.authorization.ProtocolAuthorizationRestrictionType.constants.AMOUNT.name) {
			return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.INTEGER + ' ' + currency);
		} else {
			return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
		}
	},

	/**
	 *
	 * @param cmp
	 * @param modifiedColumns
	 * @param {PSAFS.protocol.authorization.ProtocolAuthorizationCarModelGridConfigurationOTO} modificationConfig
	 */
	beforeProtocolAuthorizationGridReconfigure: function (cmp, modifiedColumns, modificationConfig) {
		const numOfPreconfiguredFields = modifiedColumns[0].columns.length,
			me = this,
			promoCodeGroups = modificationConfig.promoCodeGroupFieldDefinitionList;

		for (let i = 0; i < promoCodeGroups.length; i++) {
			const newColumn = {
				text: promoCodeGroups[i].promoCode,
				tooltip: promoCodeGroups[i].promoCode,
				// minWidth: 150,
				columns: []
			};
			for (let j = 0; j < promoCodeGroups[i].fieldDefinitionList.length; j++) {
				const item = promoCodeGroups[i].fieldDefinitionList[j];
				newColumn.columns.push({
					xtype: 'numbercolumn',
					text: item.displayName,
					tooltip: item.tooltip,
					dataIndex: item.systemName,
					hideable: item.hideable,
					sortable: item.sortable,
					filterable: item.filterable,
					summaryType: 'record',
					summaryRenderer: function (value, column, field, metaData) {
						if (Ext.isEmpty(value)) {
							return '';
						}
						const protocolAuthorizationRestrictionId = value.protocolAuthorizationRestrictionId;
						me.processMetadataCls(value, metaData);
						let outValue = me.processCellValue(value.value, value.restrictionValueType.id);
						return outValue;
					},
					align: 'center',
					cellTooltip: true,
					style: {
						'text-align': 'center'
					},
					editor: {
						xtype: 'bcNumberField',
						height: 22,
						fieldStyle: 'text-align:right;'
					},
					filter: {
						xtype: 'bcFilterNumberField',
						filterValueIndex: PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.value.name,
						dataType: BC.utils.ComponentConstants.dataTypes.BigDecimal
					},
					renderer: function (value, metaData) {
						me.processMetadataCls(value, metaData);
						if (Ext.isEmpty(value.value)) {
							return '';
						} else {
							return me.processCellValue(value.value, value.restrictionValueType.id);
						}
					}
				});
			}
			modifiedColumns.push(newColumn);
		}

		//let format;
		// const discountType = this.getViewModel().get('protocolAuthorizationData').discountType;

		// for (let i = numOfPreconfiguredFields; i < modificationConfig.fields.length; i++) {
		// 	let format;
		// 	// const discountType = this.getViewModel().get('protocolAuthorizationData').discountType;
		// 	// if (!(discountType && discountType.hasOwnProperty('id'))) {
		// 	// 	return;
		// 	// }
		// 	//const headerName = modificationConfig.fields[i].name.split('_')[0],
		// 	const	filter = {
		// 			xtype: 'bcFilterNumberField',
		// 			filterValueIndex: PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.value.name,
		// 			dataType: BC.utils.ComponentConstants.dataTypes.BigDecimal
		// 		},
		// 		editor = {
		// 			xtype: 'bcNumberField',
		// 			height: 22,
		// 			fieldStyle: 'text-align:right;'
		// 		};
		//
		//
		//
		//
		//
		// 	if (discountType.id === PSAFS.EnumMetadata.protocol.authorization.ProtocolAuthorizationRestrictionType.constants.ALL.name) {
		// 		const columnP = modificationConfig.fields[i],
		// 			columnA = modificationConfig.fields[++i];
		//
		// 		modifiedColumns[modifiedColumns.length] = {
		// 			text: headerName,
		// 			tooltip: headerName,
		// 			minWidth: 130,
		// 			columns: [
		// 				{
		// 					xtype: 'numbercolumn',
		// 					text: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTabController.columns.PERCENTAGE,
		// 					tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTabController.columns.PERCENTAGE_TOOLTIP,
		// 					dataIndex: columnP.name,
		// 					hidden: !columnP.isSelected,
		// 					align: 'center',
		// 					cellTooltip: true,
		// 					format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT,
		// 					style: {
		// 						'text-align': 'center'
		// 					},
		// 					editor: editor,
		// 					filter: filter,
		// 					renderer: function (value, metaData, record) {
		// 						const column = record.data[PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationCarModelItemOTOModel.metadata.discountValueMap.name][columnP.name];
		// 						me.processMetadataCls(column.value, metaData, record, column);
		// 						if (Ext.isEmpty(column.value)) {
		// 							return '';
		// 						} else {
		// 							return me.processCellValue(column.value, column.discountValueType.id);
		// 						}
		// 					}
		// 				},
		// 				{
		// 					xtype: 'numbercolumn',
		// 					text: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTabController.columns.AMOUNT,
		// 					tooltip: PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTabController.columns.AMOUNT_TOOLTIP,
		// 					dataIndex: columnA.name,
		// 					hidden: !columnA.isSelected,
		// 					align: 'center',
		// 					cellTooltip: true,
		// 					format: BC.utils.NumberUtils.formats.INTEGER,
		// 					style: {
		// 						'text-align': 'center'
		// 					},
		// 					filter: filter,
		// 					editor: editor,
		// 					renderer: function (value, metaData, record) {
		// 						const column = record.data[PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationCarModelItemOTOModel.metadata.discountValueMap.name][columnA.name];
		// 						me.processMetadataCls(column.value, metaData, record, column);
		// 						if (Ext.isEmpty(column.value)) {
		// 							return '';
		// 						} else {
		// 							return me.processCellValue(column.value, column.discountValueType.id);
		// 						}
		// 					}
		// 				}
		// 			]
		// 		}
		// 	} else {
		// 		let column = modificationConfig.fields[i],
		// 			tooltip,
		// 			text;
		// 		if (discountType.id === PSAFS.EnumMetadata.protocol.authorization.ProtocolAuthorizationRestrictionType.constants.PERCENTAGE.name) {
		// 			format = BC.utils.NumberUtils.formats.DECIMAL_PERCENT;
		// 			text = PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTabController.columns.PERCENTAGE;
		// 			tooltip = PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTabController.columns.PERCENTAGE_TOOLTIP;
		// 		} else {
		// 			format = BC.utils.NumberUtils.formats.INTEGER;
		// 			text = PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTabController.columns.AMOUNT;
		// 			tooltip = PSAFS.i18n.text.protocol.authorization.AuthorizationBrowseTabController.columns.AMOUNT_TOOLTIP;
		// 		}
		// 		modifiedColumns[modifiedColumns.length] = {
		// 			text: headerName,
		// 			tooltip: headerName,
		// 			minWidth: 130,
		// 			columns: [
		// 				{
		// 					xtype: 'numbercolumn',
		// 					text: text,
		// 					tooltip: tooltip,
		// 					width: column.width,
		// 					dataIndex: column.name,
		// 					hidden: !column.isSelected,
		// 					cellTooltip: true,
		// 					format: format,
		// 					align: 'center',
		// 					style: {
		// 						'text-align': 'center'
		// 					},
		// 					filter: filter,
		// 					editor: editor,
		// 					renderer: function (value, metaData, record) {
		// 						const actualColumn = record.data[PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationCarModelItemOTOModel.metadata.discountValueMap.name][column.name];
		// 						me.processMetadataCls(actualColumn.value, metaData, record, actualColumn);
		// 						if (Ext.isEmpty(actualColumn.value)) {
		// 							return '';
		// 						} else {
		// 							return me.processCellValue(actualColumn.value, actualColumn.discountValueType.id);
		// 						}
		// 					}
		// 				}]
		// 		}
		// 	}
		// }
	},

	processMetadataCls: function (value, metaData) {
		if (Ext.isEmpty(value)) {
			return;
		}
		if (Ext.isEmpty(value.value)) {
			metaData.tdAttr += ' data-qtip=""';
		} else {
			metaData.tdAttr += ' data-qtip="' + Ext.String.htmlEncode(value.value) + '"';
		}
		metaData.tdAttr += ` data-protocolid='` + Ext.String.htmlEncode(value.protocolAuthorizationRestrictionId) + `'`;
		if (value.importError) {
			metaData.tdCls += ' cell-import-error';
		} else if (value.conflict) {
			metaData.tdCls += ' cell-conflict';
		} else if (value.value === null) {
			metaData.tdCls += ' cell-empty-value';
		}
		if (value.modificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
			metaData.tdCls += ' cell-editable';
		}
	},

	onGridCellClick: function (table, td, cellIndex, record) {
		const me = this,
			cell = table.getCell(record, cellIndex, true),
			vm = me.getViewModel(),
			v = me.getView(),
			protocolAuthorizationRestrictionId = cell.getAttribute('data-protocolid');

		if (Ext.isEmpty(protocolAuthorizationRestrictionId)) {
			return;
		}
		if(cell.hasCls('cell-editable')){
			me.openAuthorizationRestrictionDialog(protocolAuthorizationRestrictionId, false, BC.utils.BehaviorUtils.modes.edit);
		}else{
			me.openAuthorizationRestrictionDialog(protocolAuthorizationRestrictionId);
		}
	},

	openAuthorizationRestrictionDialog: function (protocolAuthorizationRestrictionId, summaryRecordFlag = false, mode = BC.utils.BehaviorUtils.modes.view) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			dialogData = {
				protocolAuthorizationRestrictionId: protocolAuthorizationRestrictionId
			};

		const dlg = v.add({
			xtype: 'psafsAuthorizationRestrictionDialog',
			viewModel: {
				data: {
					dialogData: dialogData,
					protocolAuthorizationType: vm.get('protocolAuthorizationType'),
					summaryRecordFlag: summaryRecordFlag,
					dialogMode: mode
				}
			}
		});
		dlg.on('updateSummaryRecord', me.updateSummaryRecord, me);
		dlg.show();
	},

	updateSummaryRecord: function (data) {
		const me = this,
			vm = me.getViewModel(),
			gridStore = vm.getStore('gridStore');
		gridStore.reload();
	},

	conflictErrorRenderer: function (value, field) {
		if (value > 0) {
			field.addCls('conflict-error-field-highlight');
		}
		return value;
	},

	emptyDiscountRenderer: function (value, field) {
		if (value > 0) {
			field.addCls('empty-discount-field-highlight');
		}
		return value;
	},

	onProtocolAuthorizationRenderer: function (value, metaData, record) {
		if (record.get('importError')) {
			metaData.tdCls += 'column-import-error';
		} else if (record.get('conflict')) {
			metaData.tdCls += 'column-conflict';
		} else if (record.get('emptyDiscount')) {
			metaData.tdCls += 'column-empty-value';
		}
		return value;
	},

	onInconsistencyButton: function () {
		PSAFS.MainTabPanel.openAuthorizationInconsistencyBrowseTab(this.getProtocolAuthorizationData().protocolAuthorizationId);
	},

	onDiscountTypeStoreLoad: function (store, records) {
		const me = this,
			v = me.getView(),
			discountTypeCombo = v.lookupReference('discountTypeCombo');
		if (records.length === 1 && Ext.isEmpty(discountTypeCombo.getValue())) {
			discountTypeCombo.setValue(records[0]);
		}
	},

	/**
	 * @param {BC.component.form.DateField} dateField
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onProtocolBaseConditionReferenceDateChange: function (dateField, newValue, oldValue) {
		const isProtocolBaseConditionFilterActive = this.getViewModel().get('protocolAuthorizationData.protocolAuthorizationFilter.protocolBaseConditionFilterActive');

		if (isProtocolBaseConditionFilterActive && dateField.hasFocus && dateField.isValid()) {
			this.activateRecalculateButton(dateField);
		}
	}

});