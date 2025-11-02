/**
 * Protocol Solicitation Detail Tab Controller
 *
 * @author bretislav.kindl
 * @since 03.03.2023
 */
Ext.define('PSAFS.view.protocol.solicitation.ProtocolSolicitationDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolSolicitationDetailTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.NumberField',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.CommonUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.NumberUtils',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'Ext.util.Format',
		'PSAFS.i18n',
		'PSAFS.modelGen.common.BigDecimalCellValueOTOModel',
		'PSAFS.modelGen.common.StringCellValueOTOModel',
		'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelItemOTOModel',
		'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarPoolCarCountCellValueOTOModel',
		'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarPoolSegmentItemOTOModel',
		'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationITOModel'
	],

	uses: [
		'BC.component.form.FileUploadField',
		'Ext.form.field.Radio',
		'PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCommentDataOTOModel'
	],

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		let params, url;

		url = 'protocolSolicitation/readProtocolSolicitationDataForNew.json';
		params = {
			customerId: vm.get('customerId'),
			dealerId: null
		};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.solicitation.ProtocolSolicitationDataOTO} data */
				const data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('protocolSolicitationId', data.protocolSolicitationId);
						vm.set('protocolSolicitationData', data);
						me.loadCarPoolGrid(data.carPoolData);
						vm.getStore('commentDocumentListStore').loadRawData(data.commentData.documentList);
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {PSAFS.protocol.solicitation.ProtocolSolicitationCarPoolDataOTO} carPoolData
	 */
	loadCarPoolGrid: function (carPoolData) {


		/** @type {BC.component.form.RadioGroup | Ext.Component} */
		const rgCarPoolType = this.lookupReference('rgCarPoolType');
		if (!rgCarPoolType.items.items.length) {
			const availableCarPoolTypeList = carPoolData.availableCarPoolTypeList;
			for (let i = 0; i < availableCarPoolTypeList.length; i++) {
				rgCarPoolType.add({
					xtype: 'radiofield',
					boxLabel: availableCarPoolTypeList[i].text,
					inputValue: availableCarPoolTypeList[i].id,
					defaultBindProperty: null,
					bind: {
						behavior: '{carPoolTypeBehavior}'
					},
					margin: '0 16 0 0'
				});
			}
		}

		/**
		 * @type {Ext.grid.Panel | Object}
		 */
		const grid = this.lookupReference('carPoolGrid');


		// grid - crate columns dynamically
		const carPoolDescriptionList = carPoolData.carPoolDescriptionList,
			newColumns = [];

		newColumns.push(BC.utils.ClassicGridUtils.getColumnByType({
			text: PSAFS.i18n.text.customer.field.label.SEGMENT,
			tooltip: PSAFS.i18n.text.customer.field.label.SEGMENT,
			metadata: PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarPoolSegmentItemOTOModel.metadata.carSegmentTitle,
			cellTooltip: true,
			menuDisabled: true,
			minWidth: 110,
			flex: 1,

			cellTooltipRenderer: function (value, record) {
				if (!Ext.isEmpty(record)) {
					let data = record.getData();
					if (!Ext.isEmpty(data) && data.hasOwnProperty('carSegmentTooltip')) {
						return data.carSegmentTooltip;
					}
				}
				return value;
			}
		}));

		const carPoolColumnWidth = 90;

		for (let i = 0; i < carPoolDescriptionList.length; i++) {
			newColumns.push(BC.utils.ClassicGridUtils.getColumnByType({
				text: carPoolDescriptionList[i].label,
				tooltip: carPoolDescriptionList[i].label,
				metadata: {
					name: carPoolDescriptionList[i].brandIdent,
					dataType: BC.utils.ComponentConstants.dataTypes.integer
				},
				menuDisabled: true,
				showEditIcon: true,
				editor: {
					xtype: 'bcNumberField',
					fieldStyle: 'text-align:center;',
					minValue: 1
				},
				align: 'center',
				summaryType: 'sum',
				/**
				 *
				 * @param {PSAFS.protocol.solicitation.ProtocolSolicitationCarPoolCarCountCellValueOTO} value
				 * @param meta
				 * @return {*}
				 */
				renderer: function (value, meta) {      //bcCellEditingPlugin is not adding this class to td, so append class to td.
					if (BC.utils.BehaviorUtils.isEnabled(carPoolData.protocolSolicitationCarPoolModificationPermissionLevel) && BC.utils.BehaviorUtils.isEnabled(value.modificationPermissionLevel)) {
						meta.tdCls += ' bc-editable-cell';
					}
					if (value.highlighted) {
						meta.tdCls += ' protocolSolicitationCarPoolCarCountCell-highlighted';
					}
					return value.value;
				},
				width: carPoolColumnWidth
			}));
		}

		let gridWidth = 120 + carPoolColumnWidth * carPoolDescriptionList.length;
		if (gridWidth < 800) {
			gridWidth = 800;
		}
		this.lookupReference('rightContainer').setWidth(gridWidth);

		if (grid.containsFocus) {//removes focus before reconfigure to prevent grid error
			grid.editingPlugin.cancelEdit()
		}

		// grid.enableLocking = true; //it must be set here  (if it is set to "true" during grid.initComponent Ext fails)
		grid.reconfigure(null, newColumns);
		this.decodeCarCountMaps(carPoolData.carPoolSegmentList);
		grid.getStore().loadRawData(carPoolData.carPoolSegmentList);
	},

	/**
	 * @param {PSAFS.protocol.solicitation.ProtocolSolicitationCarPoolSegmentItemOTO[]} carPoolSegmentList
	 * @private
	 */
	decodeCarCountMaps: function (carPoolSegmentList) {
		let item;
		for (let i = 0; i < carPoolSegmentList.length; i++) {
			item = carPoolSegmentList[i];
			for (const property in item.carCountMap) {
				item[property] = item.carCountMap[property];
			}
		}
	},

	onBeforeCarPoolCellEdit: function (editor, cell) {

		if (BC.utils.BehaviorUtils.isEnabled(this.getViewModel().get('protocolSolicitationData.carPoolData.protocolSolicitationCarPoolModificationPermissionLevel'))) {
			const m = PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarPoolCarCountCellValueOTOModel.metadata,
				cellValue = cell.record.get(cell.field);

			if (BC.utils.BehaviorUtils.isEnabled(cellValue[m.modificationPermissionLevel.name])) {
				const columnEditor = cell.column.getEditor();

				columnEditor.setMinValue(cellValue[m.minValue.name]);
				columnEditor.setMaxValue(cellValue[m.maxValue.name]);
				columnEditor.setValue(cellValue[m.value.name]);
				columnEditor.tooltip = cellValue[m.tooltip.name];

				return true;
			}
		}
		return false;
	},

	onCarPoolCellEditValidate: function (editor, cell) {
		if (cell.originalValue === cell.value || cell.value === null) {
			cell.cancel = true;
			return false;
		} else {
			return true;
		}
	},

	onCarPoolCellEdit: function (editor, cell) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let params = {
			protocolSolicitationId: vm.get('protocolSolicitationId'),
			transactionId: vm.get('protocolSolicitationData.transactionId'),
			carSegmentId: editor.getActiveRecord().get('carSegmentId'),
			brandIdent: editor.activeColumn.dataIndex,
			carCount: cell.value
		};
		// if (cell.originalValue === cell.value) {
		// 	return;
		// }
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitation/modifyProtocolSolicitationCarPoolCarCount.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.solicitation.ProtocolSolicitationCarPoolModificationResultOTO} data */
				var data = result.data;
				if (result.success && data) {
					const grid = cell.grid;
					let focusElRowIdx = null,
						focusElColIdx = null;
					// if (grid.containsFocus) {//removes focus before reconfigure to prevent grid error
					// 	const context = Ext.get(Ext.Element.getActiveElement()).component.up('celleditor').context;
					// 	focusElRowIdx = context.rowIdx;
					// 	focusElColIdx = context.colIdx;
					// 	cell.grid.editingPlugin.cancelEdit()
					// }

					vm.set('resetButtonBehavior', BC.utils.BehaviorUtils.behaviors.ENABLED);

					me.processProtocolSolicitationCommonModificationResult(data, vm);


					if (data.carPoolData) {
						vm.set('protocolSolicitationData.carPoolData', data.carPoolData);
						me.decodeCarCountMaps(data.carPoolData.carPoolSegmentList);
						vm.getStore('carPoolGridStore').loadRawData(data.carPoolData.carPoolSegmentList);
					}


					// if (focusElRowIdx !== null && focusElColIdx !== null) {
					// 	cell.grid.editingPlugin.startEditByPosition({
					// 		row: focusElRowIdx,
					// 		column: focusElColIdx
					// 	})
					// }
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onRemoveCommentDocumentListGridBtn: function (component, e) {
		const me = this,
			vm = me.getViewModel(),
			record = vm.get('commentDocumentListSelection');
		vm.getStore('commentDocumentListStore').remove(record);
		vm.set('commentDocumentListSelection', null);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onAddNewCommentDocumentListGridBtn: function (component, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		vm.set('commentDocumentListNewRecord', null);
		v.getAddCommentDocumentDialog().show();
	},

	fileNameRenderer: function (value, metadata, record) {
		if (value) {
			return BC.utils.LinkUtils.generateLink(value, function () {
				BC.utils.ResourceUtils.downloadFile("system/readDocument.downmedia", {
					docId: record.get('documentId')
				}, true);
			}, null, true);
		}
		return '';
	},

	createProtocolSolicitationITO: function () {
		const me = this,
			vm = me.getViewModel();
		let itoObject = BC.utils.RecordUtils.getByTOMetadata(vm.get('protocolSolicitationData'), PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationITOModel.metadata);
		itoObject.promoCodeId = vm.get('selectedPromoCode.id');
		itoObject.protocolTypeId = vm.get('selectedProtocolType.id');
		itoObject.scoringGroupId = vm.get('selectedScoringGroup.id');
		return itoObject;
	},

	applyProtocolSolicitationData: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		let params = me.createProtocolSolicitationITO();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitation/applyProtocolSolicitationData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.solicitation.ProtocolSolicitationModificationResultOTO} data */
				const data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						if (data.success) {
							vm.set('protocolSolicitationData.protocolInfo', data.protocolInfo);
							me.processProtocolSolicitationCommonModificationResult(data, vm);
							me.lookupReference('rightContainer').enable();
						}
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	reloadCarPoolGrid: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		let params = {
			protocolSolicitationId: vm.get('protocolSolicitationData.protocolSolicitationId'),
			transactionId: vm.get('protocolSolicitationData.transactionId')
		};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitation/readProtocolSolicitationCarPoolData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.solicitation.ProtocolSolicitationCarPoolDataOTO} data */
				const data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('protocolSolicitationData.carPoolData', data);
						me.loadCarPoolGrid(data);
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onProtocolTypeChange: function (component, newValue, oldValue) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		if (component.hasFocus || (component.picker && component.picker.hasFocus)) {

			vm.set('protocolSolicitationData.protocolType', newValue);
			vm.set('selectedPromoCode', null);
			vm.notify();
			if (this.lookupReference('protocolSolicitationInfoForm').isValid()) {
				this.lookupReference('rightContainer').enable();
				this.applyProtocolSolicitationData();
			} else {
				this.lookupReference('rightContainer').disable();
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
			v = me.getView();
		if (component.hasFocus || (component.picker && component.picker.hasFocus)) {


			vm.set('protocolSolicitationData.scoringGroup', newValue);
			vm.set('selectedPromoCode', null);
			vm.notify();
			if (this.lookupReference('protocolSolicitationInfoForm').isValid()) {
				this.lookupReference('rightContainer').enable();
				this.applyProtocolSolicitationData();
			} else {
				this.lookupReference('rightContainer').disable();
			}
		}
	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onPromoCodeChange: function (component, newValue, oldValue) {
		const me = this,
			v = me.getView(),
			form = v.lookupReference('protocolSolicitationInfoForm');
		if (component.hasFocus && form.isValid()) {
			this.applyProtocolSolicitationData();
		}
	},

	carModelNameRenderer: function (value, metaData, record) {
		return (value)
			? (record.get(PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelItemOTOModel.metadata.carModelId.name))
				? value
				: '<strong>' + value + '</strong>'
			: '';
	},

	carModelDiscountRenderer: function (value, metaData, record) {
		return (value)
			? (record.get('defaultDiscount'))
				? '<span style="color:green">' + Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT) + '</span>'
				: Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT)
			: '';
	},

	carModelRequestedDiscountRenderer: function (value, metaData, record) {
		if (!Ext.isEmpty(value) && value.hasOwnProperty('modificationPermissionLevel') && value.modificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			metaData.tdCls += ' bc-editable-cell';
		}

		return (Ext.isObject(value) && !Ext.isEmpty(value.value))
			? (record.get('defaultDiscount'))
				? '<span style="color:green">' + Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT) + '</span>'
				: Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT)
			: '';
	},

	onRequestedCarCountRenderer: function (value, metaData, record) {
		if (!Ext.isEmpty(value) && value.hasOwnProperty('modificationPermissionLevel') && value.modificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			metaData.tdCls += ' bc-editable-cell';
		}
		if (!Ext.isEmpty(value) && value.hasOwnProperty('value')) {
			return Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.INTEGER);
		}
		return '';
	},

	onOtherCarRequestedCarCountRenderer: function (value, row, fieldName, metaData) {
		if (!Ext.isEmpty(value) && value.hasOwnProperty('modificationPermissionLevel') && value.modificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			metaData.tdCls += ' bc-editable-cell';
		}
		if (!Ext.isEmpty(value) && value.hasOwnProperty('value')) {
			return Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.INTEGER);
		}
		return '';
	},

	onCarModelCommentRenderer: function (value, metaData, record) {
		if (!Ext.isEmpty(value) && value.hasOwnProperty('modificationPermissionLevel') && value.modificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			metaData.tdCls += ' bc-editable-cell';
		}
		if (!Ext.isEmpty(value) && value.hasOwnProperty('value')) {
			return value.value;
		}
		return '';
	},

	onBeforeModelCellEdit: function (plugin, cell) {
		const m = PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelItemOTOModel.metadata;
		if (this.getViewModel().get('tabMode') === BC.utils.BehaviorUtils.modes.view) {
			return false;
		}
		if (cell.column.dataIndex === m.requestedDiscount.name || cell.column.dataIndex === m.requestedCarCount.name) {
			if (cell.record.get(cell.column.dataIndex)[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.modificationPermissionLevel.name] === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
				cell.column.getEditor().setMaxValue(cell.record.get(cell.column.dataIndex)[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.maxValue.name]);
				cell.column.getEditor().setMinValue(cell.record.get(cell.column.dataIndex)[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.minValue.name]);
				return true;
			}
		} else if (cell.column.dataIndex === m.carModelComment.name) {
			if (cell.record.get(cell.column.dataIndex)[PSAFS.modelGen.common.StringCellValueOTOModel.metadata.modificationPermissionLevel.name] === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
				return true;
			}
		}
		return false;
	},

	onModelCellEdit: function (editor, cell) {
		if (cell.field === PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelItemOTOModel.metadata.requestedDiscount.name) {
			this.modifyRequestedDiscount(cell);
		} else if (cell.field === PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelItemOTOModel.metadata.requestedCarCount.name) {
			this.modifyRequestedCarCount(cell);
		} else if (cell.field === PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelItemOTOModel.metadata.carModelComment.name) {
			this.modifyCarModelComment(cell);
		}
	},

	/**
	 * @param {PSAFS.protocol.solicitation.ProtocolSolicitationCarModelModificationResultOTO} data
	 */
	processProtocolSolicitationCarModelModificationResult: function (data) {
		const vm = this.getViewModel();

		this.processProtocolSolicitationCommonModificationResult(data, vm);

		if (!Ext.isEmpty(data.currentProtocolSolicitationCarModelItem)) {
			vm.getStore('carModelGridStore').getById(data.currentProtocolSolicitationCarModelItem.carModelId).set(data.currentProtocolSolicitationCarModelItem);
			vm.set('modelDiscountSelectedRecord', data.currentProtocolSolicitationCarModelItem);
		}
	},

	/**
	 * Prepares data filter parameter - This format is necessary for used java controller.
	 *
	 * @param store
	 * @returns Data filter
	 */
	prepareDataFilter: function (store) {
		var options = {},
			proxy = store.getProxy();

		store.setLoadOptions(options);

		var operation = proxy.createOperation('read', options),
			params = proxy.getParams(operation);

		if (params.simpleCriteria) {
			params.simpleCriteria = Ext.JSON.decode(params.simpleCriteria);
		}
		if (params.sort) {
			params.sort = Ext.JSON.decode(params.sort);
		}

		return params;
	},

	modifyRequestedDiscount: function (cell) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let params = {
			carModelId: cell.record.get(PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelItemOTOModel.metadata.carModelId.name),
			protocolSolicitationId: vm.get('protocolSolicitationData.protocolSolicitationId'),
			transactionId: vm.get('protocolSolicitationData.transactionId'),
			discount: cell.value
		};
		Ext.merge(params, this.prepareDataFilter(vm.getStore('carModelGridStore')));
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitation/modifyRequestedCarModelDiscount.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.solicitation.ProtocolSolicitationCarModelModificationResultOTO} data
				 */
				const data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						me.processProtocolSolicitationCarModelModificationResult(data);
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	modifyRequestedCarCount: function (cell) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let params = {
			carModelId: cell.record.get(PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelItemOTOModel.metadata.carModelId.name),
			protocolSolicitationId: vm.get('protocolSolicitationData.protocolSolicitationId'),
			transactionId: vm.get('protocolSolicitationData.transactionId'),
			carCount: cell.value,
		};
		Ext.merge(params, this.prepareDataFilter(vm.getStore('carModelGridStore')));
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: (params.carModelId)
					? 'protocolSolicitation/modifyRequestedCarModelCarCount.json'
					: 'protocolSolicitation/modifyRequestedOtherCarModelsCarCount.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.solicitation.ProtocolSolicitationCarModelModificationResultOTO} data
				 */
				const data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						me.processProtocolSolicitationCarModelModificationResult(data);
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	modifyCarModelComment: function (cell) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let params = {
			carModelId: cell.record.get(PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelItemOTOModel.metadata.carModelId.name),
			protocolSolicitationId: vm.get('protocolSolicitationData.protocolSolicitationId'),
			transactionId: vm.get('protocolSolicitationData.transactionId'),
			comment: cell.value
		};
		Ext.merge(params, this.prepareDataFilter(vm.getStore('carModelGridStore')));
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitation/modifyRequestedCarModelComment.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.solicitation.ProtocolSolicitationCarModelModificationResultOTO} data
				 */
				const data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						me.processProtocolSolicitationCarModelModificationResult(data);
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},


	onCommitCarPoolBtn: function () {
		this.commitCarPool();
	},

	commitCarPool: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			confirmedMessageCodeList = vm.get('confirmedMessageCodeList');


		let params = {
			protocolSolicitationId: vm.get('protocolSolicitationData.protocolSolicitationId'),
			transactionId: vm.get('protocolSolicitationData.transactionId'),
			confirmedMessageCodeList: null
		};

		if (confirmedMessageCodeList && confirmedMessageCodeList.length > 0) {
			params.confirmedMessageCodeList = confirmedMessageCodeList;
		}

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitation/applyProtocolSolicitationCarPoolData.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.solicitation.ProtocolSolicitationCarPoolModificationResultOTO} data
				 */
				const data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

						me.processProtocolSolicitationCommonModificationResult(data, vm, false);

						vm.set('protocolSolicitationData.carPoolData', data.carPoolData);
						me.loadCarPoolGrid(data.carPoolData);

						if (Ext.isEmpty(data.skippableMessageList)) {
							vm.set('skippedValidationMessageList', null);
						}

						if (!data.success) {
							if (data.message === null) {
								if (data.skippableMessageList && data.skippableMessageList.length > 0) {
									me.showSkippableMessageList(data.skippableMessageList);
								}
							} else {
								BC.utils.MessageUtils.showMsgBox(data.message);
							}
						}

					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {PSAFS.common.SkippableMessageOTO[]} skippableMessageList
	 * @param {number} skippableMessageListPosition
	 * @param {BC.LocalizedEnumOTO[]|String[]} confirmedMessageCodeList
	 */
	showSkippableMessageList: function (skippableMessageList, skippableMessageListPosition = 0, confirmedMessageCodeList = []) {
		let me = this;
		if (skippableMessageList.length > skippableMessageListPosition) {
			let msg = skippableMessageList[skippableMessageListPosition];
			if (msg.skippable) {
				Ext.Msg.show({
					title: msg.messageType.text,
					message: msg.text,
					buttons: Ext.Msg.YESNO,
					icon: BC.Msg[msg.messageType.id],
					fn: function (btn) {
						if (btn === 'yes') {
							confirmedMessageCodeList.push(msg.messageCode);
							me.showSkippableMessageList(skippableMessageList, skippableMessageListPosition + 1, confirmedMessageCodeList);
						} else if (btn === 'no') {
							me.getViewModel().set('skippedValidationMessageList', []);
						}
					}
				});
			} else {
				BC.utils.MessageUtils.showMsgBox(
					{
						msg: msg.text,
						type: msg.messageType.id
					}, function () {
						me.showSkippableMessageList(skippableMessageList, skippableMessageListPosition + 1, confirmedMessageCodeList);
					});
			}
		} else if (skippableMessageListPosition > 0 && confirmedMessageCodeList.length === skippableMessageList.length) {
			me.getViewModel().set('confirmedMessageCodeList', confirmedMessageCodeList);
			me.commitCarPool();
		} else {
			me.getViewModel().set('confirmedMessageCodeList', []);
		}
	},

	/**
	 *
	 * @param {PSAFS.protocol.solicitation.ProtocolSolicitationCommonModificationResultOTO | PSAFS.protocol.solicitation.ProtocolSolicitationCarModelModificationResultOTO} modificationResult
	 * @param {Ext.app.ViewModel} vm
	 * @param {boolean} processMessage
	 */
	processProtocolSolicitationCommonModificationResult: function (modificationResult, vm, processMessage = true) {
		vm.set('protocolSolicitationData.protocolSolicitationCarModelApplyingPermissionLevel', modificationResult.protocolSolicitationCarModelApplyingPermissionLevel);
		vm.set('protocolSolicitationData.protocolSolicitationSelectionApplyingPermissionLevel', modificationResult.protocolSolicitationSelectionApplyingPermissionLevel);
		vm.set('protocolSolicitationData.protocolSolicitationCarPoolApplyingPermissionLevel', modificationResult.protocolSolicitationCarPoolApplyingPermissionLevel);
		vm.set('protocolSolicitationData.protocolSolicitationSubmittingPermissionLevel', modificationResult.protocolSolicitationSubmittingPermissionLevel);

		if (modificationResult.carModelDataRefreshNeeded) {
			vm.getStore('carModelGridStore').reload();
		}
		if (modificationResult.carPoolDataRefreshNeeded) {
			this.reloadCarPoolGrid();
		}
		if (processMessage && modificationResult.message) {
			BC.utils.MessageUtils.showMsgBox(modificationResult.message);
		}
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onCarModelCommit: function (component, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let params = me.createProtocolSolicitationCommentDataITO();
		params.protocolSolicitationId = vm.get('protocolSolicitationData.protocolSolicitationId');
		params.transactionId = vm.get('protocolSolicitationData.transactionId');

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitation/applyProtocolSolicitationCarModelData.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.solicitation.ProtocolSolicitationCarModelDataModificationResultOTO} data
				 */
				const data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

						if (data.message) {
							BC.utils.MessageUtils.showMsgBox(data.message);
						}

						if (data.success && data.newProtocolSolicitationData) {
							vm.set('protocolSolicitationData', data.newProtocolSolicitationData);
							vm.set('protocolSolicitationId', data.newProtocolSolicitationData.protocolSolicitationId);
							vm.notify();

							me.loadCarPoolGrid(data.newProtocolSolicitationData.carPoolData);
							vm.getStore('commentDocumentListStore').loadRawData(data.newProtocolSolicitationData.commentData.documentList);
							vm.getStore('carModelGridStore').reload();
						}
					});
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	createProtocolSolicitationCommentDataITO: function () {
		const fileUploadFields = this.getView().query('bcFileUploadField'),
			r = {
				comment: this.getViewModel().get('protocolSolicitationData.commentData.comment'),
				documentIdList: []
			};

		let documentId;
		for (let i = 0; i < fileUploadFields.length; i++) {
			documentId = BC.utils.RecordUtils.idOf(fileUploadFields[i].getValue());
			if (documentId) {
				r.documentIdList.push(documentId);
			}
		}

		return r;
	},

	onSave: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		if (me.isValid()) {
			let params = me.createProtocolSolicitationCommentDataITO();
			params.protocolSolicitationId = vm.get('protocolSolicitationData.protocolSolicitationId');
			params.transactionId = vm.get('protocolSolicitationData.transactionId');
			v.setLoading(true);
			BC.utils.RequestUtils
				.ajax({
					url: 'protocolSolicitation/submitProtocolSolicitationTransaction.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				})
				.then(function (result) {
					if (result.success) {
						if (v.hasListener('datachanged')) {
							v.fireEvent('datachanged');
						}
						BC.utils.MessageUtils.showMsgBox(
							{
								title: BC.i18n.text.common.dlg.info.TITLE,
								msg: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTabController.msg.COMMIT_TRANSACTION_INFO,
								type: BC.utils.MessageUtils.types.INFO
							},
							function () {
								v.destroy();
							}
						);
					}
				})
				.always(v.setLoading.bind(v, false))
				.done();
		}
	},

	isValid: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			commentDataForm = v.lookupReference('commentDataForm'),
			protocolSolicitationInfoForm = v.lookupReference('protocolSolicitationInfoForm');
		if (!commentDataForm.isValid()) {
			BC.utils.MessageUtils.showMsgBox({
				type: BC.utils.MessageUtils.types.ERROR,
				msg: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.msg.commentData.ERROR
			});
			return false;
		}
		if (!protocolSolicitationInfoForm.isValid()) {
			BC.utils.MessageUtils.showMsgBox({
				type: BC.utils.MessageUtils.types.ERROR,
				msg: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.msg.protocolSolicitationInfo.ERROR
			});
			return false;
		}
		// if (!vm.get('protocolSolicitationData.carPoolData.carPoolApplied')) {
		// 	BC.utils.MessageUtils.showMsgBox({
		// 		type: BC.utils.MessageUtils.types.ERROR,
		// 		msg: PSAFS.i18n.text.view.protocol.solicitation.ProtocolSolicitationDetailTab.msg.carPool.ERROR
		// 	});
		// 	return false;
		// }
		return true;
	},

	rollbackAndClose: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let params = {
			protocolSolicitationId: vm.get('protocolSolicitationData.protocolSolicitationId'),
			transactionId: vm.get('protocolSolicitationData.transactionId')
		};
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitation/rollbackProtocolSolicitationTransaction.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					v.destroy();
				}
			})
			.done();
	},

	onCancel: function () {
		const me = this;
		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.rollbackAndClose();
				}
			}
		);
	},

	validDateValueRenderer: function () {
		const me = this,
			vm = me.getViewModel();
		let validSince = vm.get('protocolSolicitationData.protocolInfo.validSince'),
			validUntil = vm.get('protocolSolicitationData.protocolInfo.validUntil');
		if (validSince && validUntil) {
			return BC.utils.DateUtils.formatDate(validSince, BC.utils.DateUtils.formats.DATE_ONLY) + ' - ' + BC.utils.DateUtils.formatDate(validUntil, BC.utils.DateUtils.formats.DATE_ONLY);
		}
		return '';
	},

	//Document list

	/**
	 * @private
	 */
	uniqueFileUploadFieldCounter: 0,

	onFileChange: function () {
		const me = this,
			v = me.getView(),
			documentList = v.lookupReference(PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCommentDataOTOModel.metadata.documentList.name);

		documentList.add({
			xtype: 'bcFileUploadField',
			downloadAllowed: true,
			instantUpload: true,
			emptyText: true,
			required: false,
			listeners: {
				download: 'onDocumentClick'
			},
			fileField: {
				emptyText: BC.i18n.text.common.msg.attachDocument.TEXT,
				listeners: {
					change: 'onFileChange'
				}
			},
			removeButton: {
				listeners: {
					click: 'onRemoveBtnClick'
				}
			},
			metadata: { dataType: 'BCiKeyValueOTO', name: 'document_' + me.uniqueFileUploadFieldCounter }
			//metadata: { dataType: 'BCiKeyValueOTO', name: 'document' }
		});
		me.uniqueFileUploadFieldCounter = me.uniqueFileUploadFieldCounter + 1;
	},

	onRemoveBtnClick: function (cmp) {
		const me = this,
			fileUploadField = cmp.up('bcFileUploadField');
		fileUploadField.destroy();
	},

	onDocumentClick: function (value) {
		BC.utils.ResourceUtils.downloadFile("system/readDocument.downmedia",
			{ "docId": value.id },
			true
		);
	},

	/**
	 * @param {Ext.data.Store} store
	 * @param {Ext.data.operation.Operation} operation
	 */
	onPromoCodeStoreBeforeLoad: function (store, operation) {
		operation.getProxy().extraParams['protocolTypeId'] = BC.utils.RecordUtils.idOf(operation.getProxy().extraParams['protocolTypeId']);
		operation.getProxy().extraParams['scoringGroupId'] = BC.utils.RecordUtils.idOf(operation.getProxy().extraParams['scoringGroupId']);
	},


	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} response
	 */
	onCarModelGridStoreResponseData: function (store, response) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.solicitation.ProtocolSolicitationCarModelBrowseViewOTO} */
			d = response.data;

		//Conditional add Null-object to Store to avoid critical application freeze, if ProtocolSolicitationCarModelItem object is null
		(d.protocolSolicitationOtherCarModelsItem === null)
			? d.data.push(BC.utils.RecordUtils.createNullTOByMetadata(PSAFS.modelGen.protocol.solicitation.ProtocolSolicitationCarModelItemOTOModel.metadata))
			: d.data.push(d.protocolSolicitationOtherCarModelsItem);

		(d.message)
			? vm.set('carModelTitle', d.message)
			: vm.set('carModelTitle', '');
	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onCarPoolTypeChanged: function (component, newValue, oldValue) {
		let hasFocus = false;
		for (let i = 0; i < component.items.items.length; i++) {
			if (component.items.items[i].hasFocus) {
				hasFocus = true;
				break;
			}
		}
		if (hasFocus) {
			this.getViewModel().set('protocolSolicitationData.carPoolData.carPoolType', newValue);
			this.getViewModel().notify();
			this.changeCarPoolType();
		}
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onCarPoolReset: function (component, e) {
		this.changeCarPoolType(true);
	},

	/**
	 *
	 * @param {boolean} [resetCarPool]
	 */
	changeCarPoolType: function (resetCarPool = false) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {
				protocolSolicitationId: vm.get('protocolSolicitationId'),
				transactionId: vm.get('protocolSolicitationData.transactionId'),
				carPoolType: BC.utils.RecordUtils.idOf(vm.get('protocolSolicitationData.carPoolData.carPoolType')),
				resetCarPool: resetCarPool,
			};

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolSolicitation/modifyProtocolSolicitationCarPool.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.solicitation.ProtocolSolicitationCarPoolModificationResultOTO} data */
				var data = result.data;
				if (result.success && data) {

					//TODO PDA
					// if (data.carPoolConfirmationNeeded) {
					// 	BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, data.message.text,
					// 		function (choice) {
					// 			if (choice === 'yes') {
					// 				me.commitCarPool(true);
					// 			}
					// 		});
					// } else {
					// 	BC.utils.MessageUtils.showMsgBox(data.message);
					// }

					if (resetCarPool) {
						vm.set('resetButtonBehavior', BC.utils.BehaviorUtils.behaviors.DISABLED);
					}

					if (data.message) {
						BC.utils.MessageUtils.showMsgBox(data.message);
					}
					if (data.carModelDataRefreshNeeded) {
						vm.getStore('carModelGridStore').reload();
					}
					if (data.carPoolData) {
						vm.set('protocolSolicitationData.carPoolData', data.carPoolData);
						me.decodeCarCountMaps(data.carPoolData.carPoolSegmentList);
						vm.getStore('carPoolGridStore').loadRawData(data.carPoolData.carPoolSegmentList);
					}
					if (data.carPoolDataRefreshNeeded) {
						me.reloadCarPoolGrid();
					}

					vm.set('protocolSolicitationData.protocolSolicitationCarPoolApplyingPermissionLevel', data.protocolSolicitationCarPoolApplyingPermissionLevel);
					vm.set('protocolSolicitationData.protocolSolicitationSelectionApplyingPermissionLevel', data.protocolSolicitationSelectionApplyingPermissionLevel);
					vm.set('protocolSolicitationData.protocolSolicitationCarModelApplyingPermissionLevel', data.protocolSolicitationCarModelApplyingPermissionLevel);
					vm.set('protocolSolicitationData.protocolSolicitationSubmittingPermissionLevel', data.protocolSolicitationSubmittingPermissionLevel);


				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},


});