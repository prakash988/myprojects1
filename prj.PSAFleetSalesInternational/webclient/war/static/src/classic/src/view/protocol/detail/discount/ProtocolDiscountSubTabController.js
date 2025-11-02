/**
 * Protocol Discount Sub Tab Controller
 *
 * @author petr.darbujan
 * @since 26.10.2020
 */
Ext.define('PSAFS.view.protocol.detail.discount.ProtocolDiscountSubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProtocolDiscountSubTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.NumberUtils',
		'Ext.util.Format',
		'PSAFS.component.protocol.carModelListDialog.CarModelListDialog',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel',
		'PSAFS.modelGen.protocol.discount.ProtocolCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.discount.ProtocolCarModelBrowseViewOTOModel',
		'PSAFS.view.protocol.detail.discount.dialog.CarModelOptionAssignmentDialog',
		'PSAFS.view.protocol.detail.discount.dialog.CarModelVersionDialog'
	],

	uses: [
		'PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel',
		'PSAFS.view.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog'
	],

	/**
	 * @inheritDoc
	 * @function getView
	 * @returns {PSAFS.view.protocol.detail.discount.ProtocolDiscountSubTab}
	 */

	onRefresh: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			store = vm.getStore('protocolDiscountStore'),
			params = {
				protocolId: vm.get('protocolId')
			};

		// The subTab can be opened directly in "edit" mode and with existing transaction as followup of Protocol-baseData-creation
		if ((vm.get('protocolDiscountSubTabMode') === BC.utils.BehaviorUtils.modes.edit) && vm.get('transactionId')) {
			vm.set('referenceDate', null);
			if (store) {
				store.reload();
			}
			return;
		}

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolDiscount/readProtocolDiscountData.json',
				params: params,
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.discount.ProtocolDiscountDataOTO} data */
				const data = result.data;

				if (result.success && data) {
					vm.getStore('availableProtocolPeriodListStore').loadRawData(data.availableProtocolPeriodList);
					vm.set('protocolDiscountSubTabRecord', data);
					if (me.lookupReference('showAllRadio').getValue() === false) {
						vm.set('referenceDate', data.defaultReferenceDate);
					}
					vm.set('minimalReferenceDate', data.minimalReferenceDate);
					vm.set('maximalReferenceDate', data.maximalReferenceDate);
					vm.set('protocolCarModelValidityFieldPermissionLevel', data.protocolCarModelValidityFieldPermissionLevel);
					vm.set('protocolDiscountDataModificationPermissionLevel', data.protocolDiscountDataModificationPermissionLevel);
					vm.set('protocolRequestCreationPermissionLevel', data.protocolRequestCreationPermissionLevel);

					vm.set('profitabilityStudyData', data.profitabilityStudyData);
					if (store.isLoaded()) { //Not loaded store means the grid is not yet configured - the store will be loaded when during grid-configuration
						vm.notify();
						store.reload();
					}

				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},


	onProtocolDiscountStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.discount.ProtocolCarModelBrowseViewOTO} */
			d = data.data;

		vm.set('carModelDefinitionType', d.carModelDefinitionType);
		vm.set(
			PSAFS.modelGen.protocol.discount.ProtocolCarModelBrowseViewOTOModel.metadata.protocolCarModelListExportPermissionLevel.name,
			d.protocolCarModelListExportPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.discount.ProtocolCarModelBrowseViewOTOModel.metadata.carModelAddingPermissionLevel.name,
			d.carModelAddingPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.discount.ProtocolCarModelBrowseViewOTOModel.metadata.carModelCreationPermissionLevel.name,
			d.carModelCreationPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.discount.ProtocolCarModelBrowseViewOTOModel.metadata.carModelListAddingPermissionLevel.name,
			d.carModelListAddingPermissionLevel
		);
		if (vm.get('transactionId')) {
			vm.set('protocolCarModelModificationInfo', d.protocolCarModelModificationInfo);
		}

		vm.set('carModelSelectionType', d.carModelSelectionType);
		if (d.carModelSelectionType === PSAFS.EnumMetadata.protocol.discount.ProtocolCarModelSelectionType.constants.MANUAL.name) {
			vm.set('onlyOpenCarModels', null);
			vm.set('onlySignificantCarModels', null);
		} else {
			vm.set('onlyOpenCarModels', true);
			vm.set('onlySignificantCarModels', true);
		}
	},

	onRadioShowAll: function (cmp, newValue) {
		if (newValue === true) {
			const vm = this.getViewModel();
			vm.set('dateFieldHidden', true);
			vm.set('protocolComboHidden', true);
			vm.set('referenceDate', null);
			this.lookupReference('referenceDateField').setValue(null);
			this.lookupReference('periodCombo').setValue(null);
			vm.notify();
			this.getStore('protocolDiscountStore').reload();
		}
	},

	onRadioShowAsPerValidDate: function (cmp, newValue) {
		if (newValue === true) {
			this.lookupReference('referenceDateField').setValue(Ext.Date.clearTime(new Date()));
			this.getViewModel().set('dateFieldHidden', false);
			this.getViewModel().set('protocolComboHidden', true);
			//this.getStore('protocolDiscountStore').reload();
		}
	},

	onRadioValidityPeriod: function (cmp, newValue) {
		if (newValue === true) {
			const vm = this.getViewModel(),
				periodCombo = this.lookupReference('periodCombo');
			vm.set('dateFieldHidden', true);
			vm.set('protocolComboHidden', false);
			const periodList = this.getViewModel().get('protocolDiscountSubTabRecord.availableProtocolPeriodList');
			if (periodList != null && periodList.length > 0) {
				periodCombo.setValue(periodList[periodList.length - 1].id);
			} else {
				periodCombo.setValue(null);
			}
			vm.set('referenceDate', periodCombo.getValue());
			vm.notify();
			this.getStore('protocolDiscountStore').reload();
		}
	},

	/**
	 *
	 * @param {Ext.form.field.Date} cmp
	 * @param val
	 */
	onReferenceDateSelect: function (cmp, val) {
		if (!val || !cmp.isValid()) {
			return;
		}
		const store = this.getViewModel().getStore('protocolDiscountStore');
		if (this.lookupReference('showAllRadio').getValue() === false) {
			this.getViewModel().set('referenceDate', val);
		}
		this.getViewModel().notify();
		store.reload();
	},

	onValSelect: function (cmp, val) {
		if (val) {
			const store = this.getViewModel().getStore('protocolDiscountStore');
			this.getViewModel().set('referenceDate', val.id);
			this.getViewModel().notify();
			store.reload();
		}
	},

	onBeforeCellEdit: function () {
		this.getViewModel().set('editing', true);
	},

	onAfterCellEdit: function () {
		this.getViewModel().set('editing', false);
	},

	doModifyCarModelComment: function (carModelComment, protocolCarModelId, changeTimestamp) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			store = vm.getStore('protocolDiscountStore'),
			params = {
				protocolCarModelId: protocolCarModelId,
				transactionId: vm.get('transactionId'),
				carModelComment: carModelComment,
				changeTimestamp: changeTimestamp,
				dataFilter: this.prepareDataFilter(store)
			};

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolDiscount/modifyProtocolCarModelCarModelComment.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				const data = result.data;

				if (result.success && data) {
					me.processCarModelModificationResult(data.currentProtocolCarModelItem);
					vm.set('profitabilityStudyData', data.profitabilityStudyData);
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	doModifyCarCount: function (carCount, protocolCarModelId, changeTimestamp) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			store = vm.getStore('protocolDiscountStore'),
			params = {
				protocolCarModelId: protocolCarModelId,
				transactionId: vm.get('transactionId'),
				carCount: carCount,
				changeTimestamp: changeTimestamp,
				dataFilter: this.prepareDataFilter(store)
			};

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolDiscount/modifyProtocolCarModelCarCount.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				const data = result.data;

				if (result.success && data) {
					me.processCarModelModificationResult(data.currentProtocolCarModelItem);
					vm.set('profitabilityStudyData', data.profitabilityStudyData);
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	doModifyDiscount: function (discount, protocolCarModelId, changeTimestamp) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			store = vm.getStore('protocolDiscountStore'),
			params = {
				protocolCarModelId: protocolCarModelId,
				transactionId: vm.get('transactionId'),
				discount: discount,
				changeTimestamp: changeTimestamp,
				dataFilter: this.prepareDataFilter(store)
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolDiscount/modifyProtocolCarModelDiscount.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {PSAFS.protocol.discount.ProtocolCarModelModificationResultOTO} */
				const data = result.data;

				if (result.success && data) {
					me.processCarModelModificationResult(data.currentProtocolCarModelItem);
					vm.set('profitabilityStudyData', data.profitabilityStudyData);

					if (data.message) {
						BC.utils.MessageUtils.showMsgBox(data.message);
					}
				}

			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	doModifyDiscountType: function (discountType, protocolCarModelId, changeTimestamp) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			store = vm.getStore('protocolDiscountStore'),
			params = {
				protocolCarModelId: protocolCarModelId,
				transactionId: vm.get('transactionId'),
				discountType: discountType,
				changeTimestamp: changeTimestamp,
				dataFilter: this.prepareDataFilter(store)
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolDiscount/modifyProtocolCarModelDiscountType.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {PSAFS.protocol.discount.ProtocolCarModelModificationResultOTO} */
				const data = result.data;

				if (result.success && data) {
					me.processCarModelModificationResult(data.currentProtocolCarModelItem);
					vm.set('profitabilityStudyData', data.profitabilityStudyData);

					if (data.message) {
						BC.utils.MessageUtils.showMsgBox(data.message);
					}
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	doModifyDealerRestMargin: function (value, protocolCarModelId, changeTimestamp) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			store = vm.getStore('protocolDiscountStore'),
			params = {
				protocolCarModelId: protocolCarModelId,
				transactionId: vm.get('transactionId'),
				dealerRestMargin: value,
				changeTimestamp: changeTimestamp,
				dataFilter: this.prepareDataFilter(store)
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolDiscount/modifyProtocolCarModelDealerRestMargin.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {PSAFS.protocol.discount.ProtocolCarModelModificationResultOTO} */
				const data = result.data;

				if (result.success && data) {
					me.processCarModelModificationResult(data.currentProtocolCarModelItem);
					vm.set('profitabilityStudyData', data.profitabilityStudyData);

					if (data.message) {
						BC.utils.MessageUtils.showMsgBox(data.message);
					}
				}

			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	doModifyDealerRestMarginAmount: function (value, protocolCarModelId, changeTimestamp) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			store = vm.getStore('protocolDiscountStore'),
			params = {
				protocolCarModelId: protocolCarModelId,
				transactionId: vm.get('transactionId'),
				dealerRestMarginAmount: value,
				changeTimestamp: changeTimestamp,
				dataFilter: this.prepareDataFilter(store)
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolDiscount/modifyProtocolCarModelDealerRestMarginAmount.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {PSAFS.protocol.discount.ProtocolCarModelModificationResultOTO} */
				const data = result.data;

				if (result.success && data) {
					me.processCarModelModificationResult(data.currentProtocolCarModelItem);
					vm.set('profitabilityStudyData', data.profitabilityStudyData);

					if (data.message) {
						BC.utils.MessageUtils.showMsgBox(data.message);
					}
				}

			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	doModifyPremiumComment: function (premiumComment, protocolCarModelId, changeTimestamp) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			store = vm.getStore('protocolDiscountStore'),
			params = {
				protocolCarModelId: protocolCarModelId,
				transactionId: vm.get('transactionId'),
				premiumComment: premiumComment,
				changeTimestamp: changeTimestamp,
				dataFilter: this.prepareDataFilter(store)
			};

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolDiscount/modifyProtocolCarModelPremiumComment.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				const data = result.data;

				if (result.success && data) {
					me.processCarModelModificationResult(data.currentProtocolCarModelItem);
					vm.set('profitabilityStudyData', data.profitabilityStudyData);
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {PSAFS.protocol.discount.ProtocolCarModelItemOTO} carModelItem - modification result
	 */
	processCarModelModificationResult: function (carModelItem) {
		const record = this.getStore('protocolDiscountStore').getById(carModelItem.protocolCarModelId);

		if (!record) {
			return;
		}

		if (Ext.isObject(carModelItem)) {

			/** @type {PSAFS.common.CellValueOTO} */
			let nv, cv;
			for (let key in carModelItem) {
				nv = carModelItem[key];
				cv = record.get(key);
				if (carModelItem.hasOwnProperty(key) && Ext.isObject(nv) && Ext.isObject(cv)) {
					if (nv.changeTimestamp === cv.changeTimestamp && nv.value === cv.value && nv.dirty === cv.dirty && nv.modificationPermissionLevel === cv.modificationPermissionLevel) {
						delete carModelItem[key];
					}
				} else {
					if (nv === cv) {
						delete carModelItem[key];
					}
				}
			}
		}
		record.set(carModelItem);
	},

	onColumnRender: function (value, metaData) {
		if (value.modificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			metaData.style = "height:20px;background-position: right center !important;";
			metaData.tdCls += ' bc-editable-cell';
		}
		return (value.value === null) ? '' : value.value;
	},

	onDiscountColumnRenderer: function (value, metaData) {
		if (value.modificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			metaData.style = "height:20px;background-position: right center !important;";
			metaData.tdCls += ' bc-editable-cell';
		}
		return (value.value === null) ? '' : Ext.util.Format.number(value.value, '0.00 %');
	},

	onDiscountTypeColumnRenderer: function (value, metaData) {
		if (value.modificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			metaData.style = "height:20px;background-position: right center !important;";
			metaData.tdCls += ' bc-editable-cell';
		}
		return (value && value.value) ? value.value.text : '';
	},

	onDiscountAmountColumnRenderer: function (value, metaData, record) {
		return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + record.currencySymbol);
	},

	/**
	 * This renderer is used for columns: carModelCode and carModelName
	 * @param {String} value
	 * @param metaData
	 * @param {PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel} record
	 * @returns {String}
	 */
	carModelRenderer: function (value, metaData, record) {
		const me = this,
			m = PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata;
		if (BC.utils.BehaviorUtils.isEnabled(record.get(m.carModelViewingPermissionLevel.name))) {
			const mode = (BC.utils.BehaviorUtils.isEnabled(record.get(m.carModelModificationPermissionLevel.name))
				&& (this.getViewModel().get('protocolDiscountSubTabMode') !== BC.utils.BehaviorUtils.modes.view))
				? BC.utils.BehaviorUtils.modes.edit
				: BC.utils.BehaviorUtils.modes.view;


			return BC.utils.LinkUtils.generateLink(value, function () {
				me.openCustomProtocolDiscountDialog(mode, record);
			});
		}
		return value;
	},

	onEdit: function () {
		const view = this.getView(),
			vm = this.getViewModel(),

			params = {
				protocolId: vm.get('protocolId')
			};

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolDiscount/startProtocolCarModelTransaction.json',
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {PSAFS.protocol.discount.ProtocolCarModelStartTransactionResultOTO} */
				const data = result.data;

				if (result.success && data) {
					vm.set('transactionId', data.transactionId);
					vm.set('referenceDate', null);
					vm.set('protocolCarModelModificationInfo', data.protocolCarModelModificationInfo);
					vm.notify();  //to ensure store's extraParams recalculation
					if (data.reloadRequired) {
						vm.getStore('protocolDiscountStore').reload();
					}
					vm.set('protocolDiscountSubTabMode', BC.utils.BehaviorUtils.modes.edit);
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	onSave: function () {
		const me = this,
			view = this.getView(),
			vm = this.getViewModel(),
			params = {
				protocolId: vm.get('protocolId'),
				transactionId: vm.get('transactionId')
			};

		view.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolDiscount/commitProtocolCarModelTransaction.json',
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.discount.ProtocolCarModelTransactionResultOTO} data
				 */
				const data = result.data;
				if (result.success && data) {
					vm.set('protocolDiscountSubTabMode', BC.utils.BehaviorUtils.modes.view);
					vm.set('transactionId', null);
					vm.set('protocolCarModelModificationInfo', null);
					if (data.message) {
						BC.utils.MessageUtils.showMsgBox(data.message);
					}
					vm.notify();
					me.onRefresh();
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	onEditCancel: function () {
		const me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.doEditCancel();
				}
			});
	},

	doEditCancel: function () {
		const view = this.getView(),
			vm = this.getViewModel(),
			me = this,
			params = {
				protocolId: vm.get('protocolId'),
				transactionId: vm.get('transactionId')
			};

		view.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolDiscount/rollbackProtocolCarModelTransaction.json',
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					vm.set('transactionId', null);
					vm.set('protocolCarModelModificationInfo', null);
					vm.set('protocolDiscountSubTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	onProtocolDiscountAddClick: function () {
		this.openCustomProtocolDiscountDialog(BC.utils.BehaviorUtils.modes.create, null);
	},

	openCustomProtocolDiscountDialog: function (mode, record) {
		const me = this,
			v = me.getView(),
			vm = v.getViewModel(),
			transactionId = (mode === BC.utils.BehaviorUtils.modes.view)
				? null
				: vm.get('transactionId'),
			protocolControllerName = 'protocolDiscount',
			dlg = v.add(v.getProtocolCarModelDialog()),
			params = {
				protocolId: vm.get('protocolId'),
				protocolCarModelId: record ? record.getId() : null,
				transactionId: transactionId
			};

		dlg.initDialog(
			mode,
			params,
			record,
			protocolControllerName);
	},


	/**
	 * @param {String} mode
	 * @param {PSAFS.admin.CarModelDetailOTO} carModelOTO
	 * @param {PSAFS.admin.CarModelITO} carModelITO
	 * @param {Ext.data.Model} record
	 */
	onProtocolCarModelDialogSave: function (mode, carModelOTO, carModelITO, record) {
		if (BC.utils.BehaviorUtils.modes.create === mode) {
			this.createNewModel(carModelITO);
		} else if (BC.utils.BehaviorUtils.modes.edit === mode) {
			this.modifyCarModel(carModelOTO, carModelITO, record);
		} else {
			throw 'Unsupported mode!' + mode;
		}
	},

	createNewModel: function (carModelITO) {
		const me = this,
			v = me.getView(),
			vm = v.getViewModel(),
			transactionId = vm.get('transactionId'),
			protocolId = vm.get('protocolId'),
			store = vm.getStore('protocolDiscountStore'),
			url = 'protocolDiscount/createCarModel.json',
			params = {
				transactionId: transactionId,
				carModel: carModelITO,
				protocolId: protocolId
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.discount.ProtocolCarModelModificationResultOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					const records = store.insert(0, data.currentProtocolCarModelItem);
					vm.set('protocolDiscountGridSelection', records[0]);
					vm.set('profitabilityStudyData', data.profitabilityStudyData);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {PSAFS.admin.CarModelDetailOTO} carModelOTO
	 * @param {PSAFS.admin.CarModelITO} carModelITO
	 * @param {Ext.data.Model} record
	 */
	modifyCarModel: function (carModelOTO, carModelITO, record) {
		const me = this,
			v = me.getView(),
			vm = v.getViewModel(),
			transactionId = vm.get('transactionId'),
			url = 'protocolDiscount/modifyCarModel.json',
			store = vm.getStore('protocolDiscountStore'),
			params = {
				protocolCarModelId: record.getId(),
				transactionId: transactionId,
				changeTimestamp: record.get(PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata.changeTimestamp.name),
				carModel: carModelITO,
				carModelChangeTimestamp: carModelOTO.changeTimestamp,
				dataFilter: this.prepareDataFilter(store)
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.discount.ProtocolCarModelModificationResultOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					record.set(data.currentProtocolCarModelItem);
					vm.set('profitabilityStudyData', data.profitabilityStudyData);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * Prepares data filter parameter - This format is necessary for used java controller.
	 * e.g.
	 		@RequestParam(value = "carModel") BCiCarModelITO aCarModelITO,
			@RequestParam(value = "carModelChangeTimestamp") Long aCarModelChangeTimestamp,
			@RequestParam(value = "dataFilter")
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

	onCarModelRemovalClick: function (component, rowIndex) {
		const me = this,
			v = me.getView(),
			vm = v.getViewModel(),
			transactionId = vm.get('transactionId'),
			store = vm.getStore('protocolDiscountStore'),
			mItem = PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata,
			record = store.getAt(rowIndex);

		if (!record || record.get(mItem.carModelRemovingPermissionLevel.name) !== BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
			return;
		}


		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE,
			PSAFS.i18n.text.customer.contract.DELETESELECTEDMODEL,
			function (choice) {
				if (choice === 'yes') {
					v.setLoading(true);
					BC.utils.RequestUtils
						.ajax({
							url: 'protocolDiscount/removeCarModel.json',
							params: BC.utils.RequestUtils.encodeRequestParams({
								protocolCarModelId: record.getId(),
								transactionId: transactionId
							}),
							tContext: vm.get('tContext'),
						})
						.then(function (result) {
							/**
							 * @type {PSAFS.protocol.discount.ProtocolCarModelModificationResultOTO}
							 */
							const data = result.data;
							if (result.success && data) {
								vm.getStore('protocolDiscountStore').remove(record);
								vm.set('protocolDiscountGridSelection', null);
								vm.set('profitabilityStudyData', data.profitabilityStudyData);
							}
						}).always(v.setLoading.bind(v, false))
						.done();
				}
			}
		);
	},

	onCarModelModificationClick: function (component, rowIndex) {
		const me = this,
			v = me.getView(),
			vm = v.getViewModel(),
			store = vm.getStore('protocolDiscountStore'),
			mItem = PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata,
			record = store.getAt(rowIndex);

		if (!record || record.get(mItem.carModelModificationPermissionLevel.name) !== BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
			return;
		}

		me.openCustomProtocolDiscountDialog(BC.utils.BehaviorUtils.modes.edit, record);
	},

	onAssignCarModelBtnClick: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			cCarModelSelectionType = PSAFS.EnumMetadata.protocol.discount.ProtocolCarModelSelectionType.constants,
			carModelSelectionType = vm.get('carModelSelectionType');

		let dlg;
		if (cCarModelSelectionType.SPECIFIC.name === carModelSelectionType) {
			dlg = v.getSpecificAssignCarModelDialog();
		} else if (cCarModelSelectionType.MANUAL.name === carModelSelectionType) {
			dlg = v.getManualAssignCarModelDialog();
		} else {
			throw 'Invalid selection type ' + carModelSelectionType;
		}

		dlg.show();
	},

	onAddingCarModelListBtnClick: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let dlg = v.add({
			xtype: 'psafsCarModelListDialog',
			viewModel: {
				data: {
					urlPrefix: 'protocolDiscount',
					protocolId: vm.get('protocolId'),
					transactionId: vm.get('transactionId')
				}
			}
		});
		dlg.on('datachanged', me.onRefresh, me);
		dlg.show();
	},

	reloadCarModelStore: function () {
		const me = this,
			vm = me.getViewModel(),
			store = vm.getStore('protocolCarModelStore');

		if (store) {
			store.reload();
		}
	},

	onAssignCarModel: function (selectedProtocolCarModel, protocolBaseConditionCarModelId) {
		const vm = this.getViewModel();
		/** @type {PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel} */

		if (selectedProtocolCarModel == null || !selectedProtocolCarModel.get(PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelOTOModel.metadata.selectable.name)) {
			BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.protocol.detail.discount.warning.CAR_MODEL_ALREADY_ASSIGNED);
			return;
		}

		const me = this,
			v = me.getView(),
			transactionId = vm.get('transactionId'),
			protocolId = vm.get('protocolId'),
			store = vm.getStore('protocolDiscountStore'),
			cCarModelSelectionType = PSAFS.EnumMetadata.protocol.discount.ProtocolCarModelSelectionType.constants,
			carModelSelectionType = vm.get('carModelSelectionType'),
			params = {
				protocolId: protocolId,
				transactionId: transactionId,
				protocolBaseConditionCarModelId: protocolBaseConditionCarModelId
			};
		let dlg;

		if (cCarModelSelectionType.SPECIFIC.name === carModelSelectionType) {
			dlg = v.getSpecificAssignCarModelDialog();
		} else if (cCarModelSelectionType.MANUAL.name === carModelSelectionType) {
			dlg = v.getManualAssignCarModelDialog();
		}
		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolDiscount/addCarModel.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.discount.ProtocolCarModelModificationResultOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					//Update existing or insert the new one
					const record = store.getById(data.currentProtocolCarModelItem.protocolCarModelId);
					if (record) {
						record.set(data.currentProtocolCarModelItem);
						vm.set('protocolDiscountGridSelection', record);
					} else {
						const records = store.insert(0, data.currentProtocolCarModelItem);
						vm.set('protocolDiscountGridSelection', records[0]);
					}
					if (data.message) {
						BC.utils.MessageUtils.showMsgBox(data.message);
					}
					vm.set('profitabilityStudyData', data.profitabilityStudyData);
					dlg.setLoading(false);
					dlg.hide();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	/**
	 * @param {Ext.Component} component
	 */
	onPeriodComboShow: function (component) {
		this.getStore('availableProtocolPeriodListStore').loadRawData(this.getViewModel().get('protocolDiscountSubTabRecord.availableProtocolPeriodList'));
	},

	onNewProtocolRequestEvent: function (data) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		vm.set('protocolRequestCreationPermissionLevel', BC.EnumMetadata.permissionLevel.constants.DISABLED.name);
		if (v.hasListener('newprotocolrequest')) {
			v.fireEvent('newprotocolrequest', data);
		}
	},

	/**
	 * @param {String| null} value
	 * @param metadata
	 * @param {PSAFS.protocol.discount.ProtocolCarModelItemOTO} record
	 * @returns {string}
	 */
	carModelVersionCountRenderer: function (value, metadata, record) {
		const me = this,
			vm = me.getViewModel();
		if (vm.get('protocolDiscountSubTabMode') === BC.utils.BehaviorUtils.modes.edit && record.get(PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata.carModelVersionAssignmentModificationPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			if (metadata.column.metadata.name === PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata.protocolCarModelVersionCount.name) {
				metadata.tdCls += ' bc-editable-cell';
			}
		}
		if (record.get(PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata.carModelVersionAssignmentViewingPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			return BC.utils.LinkUtils.generateLink(value, function () {
				me.openCarModelVersionAssignmentDialog(record);
			});
		}
		return value;
	},

	openCarModelVersionAssignmentDialog: function (record) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			subTabMode = vm.get('protocolDiscountSubTabMode');
		let transactionId = vm.get('transactionId'),
			protocolCarModelId = record.get(PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata.protocolCarModelId.name),
			changeTimestamp = record.get(PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata.changeTimestamp.name),
			dlgMode = subTabMode;
		vm.set('protocolDiscountGridSelection', record);
		if (dlgMode === BC.utils.BehaviorUtils.modes.edit && record.get(PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata.carModelVersionAssignmentModificationPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.DISABLED.name) {
			dlgMode = BC.utils.BehaviorUtils.modes.view;
		}
		if (dlgMode === BC.utils.BehaviorUtils.modes.view) {
			transactionId = null;
		}
		let dlg = v.add({
			xtype: 'psafsCarModelVersionDialog',
			viewModel: {
				data: {
					dialogMode: dlgMode,
					jsonControllerName: 'protocolDiscount',
					dialogContext: {
						transactionId: transactionId,
						changeTimestamp: changeTimestamp,
						protocolCarModelId: protocolCarModelId
					}
				}
			},
			listeners: {
				dialogdatachanged: me.carModelOptionAssignmentDialogDataChanged.bind(me)
			},
		});
		dlg.show();
	},

	/**
	 * @param {String| null} value
	 * @param metadata
	 * @param {PSAFS.protocol.discount.ProtocolCarModelItemOTO} record
	 * @returns {string}
	 */
	carModelOptionCountRenderer: function (value, metadata, record) {
		const me = this,
			vm = me.getViewModel();
		if (vm.get('protocolDiscountSubTabMode') === BC.utils.BehaviorUtils.modes.edit && record.get(PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata.carModelOptionAssignmentModificationPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			if (metadata.column.metadata.name === PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata.protocolCarModelOptionCount.name) {
				metadata.tdCls += ' bc-editable-cell';
			}
		}
		if (record.get(PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata.carModelOptionAssignmentViewingPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			return BC.utils.LinkUtils.generateLink(value, function () {
				me.openCarModelOptionAssignmentDialog(record);
			});
		}
		return value;
	},

	openCarModelOptionAssignmentDialog: function (record) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			subTabMode = vm.get('protocolDiscountSubTabMode');
		let transactionId = vm.get('transactionId'),
			protocolCarModelId = record.get(PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata.protocolCarModelId.name),
			changeTimestamp = record.get(PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata.changeTimestamp.name),
			dlgMode = subTabMode;
		vm.set('protocolDiscountGridSelection', record);
		if (dlgMode === BC.utils.BehaviorUtils.modes.edit && record.get(PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata.carModelOptionAssignmentModificationPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.DISABLED.name) {
			dlgMode = BC.utils.BehaviorUtils.modes.view;
		}
		if (dlgMode === BC.utils.BehaviorUtils.modes.view) {
			transactionId = null;
		}
		let dlg = v.add({
			xtype: 'psafsCarModelOptionAssignmentDialog',
			viewModel: {
				data: {
					dialogMode: dlgMode,
					jsonControllerName: 'protocolDiscount',
					dialogContext: {
						transactionId: transactionId,
						changeTimestamp: changeTimestamp,
						protocolCarModelId: protocolCarModelId
					}
				}
			},
			listeners: {
				dialogdatachanged: me.carModelOptionAssignmentDialogDataChanged.bind(me)
			},
		});
		dlg.show();
	},

	/**
	 * @param {PSAFS.protocol.discount.ProtocolCarModelModificationResultOTO} data
	 */
	carModelOptionAssignmentDialogDataChanged: function (data) {
		const me = this,
			vm = me.getViewModel();
		if (!Ext.isEmpty(data.currentProtocolCarModelItem)) {
			vm.get('protocolDiscountGridSelection').set(data.currentProtocolCarModelItem)
		}
		if (!Ext.isEmpty(data.message)) {
			BC.utils.MessageUtils.showMsgBox(data.message);
		}
		if (!Ext.isEmpty(data.profitabilityStudyData)) {
			vm.set('profitabilityStudyData', data.profitabilityStudyData);
		}
	},

	dealerRestMarginRenderer: function (value, metaData) {
		if (Ext.isObject(value) && !Ext.isEmpty(value)) {
			if (BC.utils.BehaviorUtils.isEnabled(value.modificationPermissionLevel)) {
				metaData.style = "height:20px;background-position: right center !important;";
				metaData.tdCls += ' bc-editable-cell';
			}
			return (value.value === null) ? '' : Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
		}
	},

	dealerRestMarginRendererAmount: function (value, metaData, record) {
		if (Ext.isObject(value) && !Ext.isEmpty(value)) {
			if (BC.utils.BehaviorUtils.isEnabled(value.modificationPermissionLevel)) {
				metaData.style = "height:20px;background-position: right center !important;";
				metaData.tdCls += ' bc-editable-cell';
			}
			return (value.value === null) ? '' : Ext.util.Format.number(value.value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + record.get('currencySymbol'));
		}
	},

	onProfitabilityStudyCarModelClick: function (view, rowIndex, colIndex, item, event, record) {
		const dlg = this.getView().add({
			xtype: 'psafsProfitabilityStudyCarModelDialog',
			viewModel: {
				data: {
					protocolCarModelId: record.get(PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata.protocolCarModelId.name),
					jsonController: 'protocolDiscount'
				}
			}
		});
		dlg.show();
	}
});