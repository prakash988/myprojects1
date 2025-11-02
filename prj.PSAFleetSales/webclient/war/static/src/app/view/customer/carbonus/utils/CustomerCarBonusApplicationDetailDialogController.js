/**
 * Customer Car Bonus Application Detail Dialog Controller
 *
 * @author adam.dressler
 * @since 15.02.2018
 */
Ext.define('PSAFS.view.customer.carbonus.utils.CustomerCarBonusApplicationDetailDialogController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerCarBonusApplicationDetailDialogController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'Ext.util.Format',
		'PSAFS.i18n',
		'PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel',
		'PSAFS.modelGen.car.CarBonusApplicationFinancingDataITOModel',
		'PSAFS.modelGen.car.CarBonusApplicationOpvDataITOModel',
		'PSAFS.modelGen.car.ChangedCarBonusApplicationITOModel',
		'PSAFS.modelGen.car.NewCarBonusApplicationITOModel',
		'PSAFS.utils.SystemInfoUtils'
	],

	/**
	 *
	 * @param {boolean} reload
	 */
	onCarBonusDlgShow: function (reload) {
		var me = this,
			view = this.getView(),
			vm = view.lookupViewModel(),
			bonusListContainer = this.getView().lookupReference('bonusListContainer'),
			dlgMode = vm.get('carBonusDlgMode'),
			isCreate = dlgMode === BC.utils.BehaviorUtils.modes.create,
			url = (isCreate)
				? 'car/readCarBonusApplicationDetailForNewCarBonusApplication.json'
				: 'car/readCarBonusApplicationDetail.json',
			params = {
				customerId: vm.get('customerId'),
				mandantContext: vm.get('mandantContext'),
				carBonusApplicationId: vm.get('dlgCarBonusApplicationId')
			},
			opvCarBonusRecord;

		if (!reload && view.isLoaded) {
			return
		}

		if (reload === true) {
			vm.set('carBonusRecord', null);
			vm.notify();
		}

		if (vm.get('carBonusRecord.customerWorkflowCode') === PSAFS.EnumMetadata.customer.CustomerWorkflowCode.constants.CUSTOMER_CAR_BONUS_APPLICATION_CREATION.name) {
			opvCarBonusRecord = vm.get('carBonusRecord');
			vm.set('opvCarBonusRecordLog', JSON.parse(JSON.stringify(opvCarBonusRecord)));
			params.opvData = BC.utils.RecordUtils.getByTOMetadata(opvCarBonusRecord, PSAFS.modelGen.car.CarBonusApplicationOpvDataITOModel.metadata);
		}

		view.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/** @type {PSAFS.car.CarBonusApplicationDetailOTO} */
				var data = result.data;

				if (result.success && result.data) {
					view.isLoaded = true;

					Ext.apply(data, opvCarBonusRecord);

					var metadata = PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata,
						bonusList = [];

					vm.set('carBonusApplicationDetailOTOLog', JSON.parse(JSON.stringify(data)));

					vm.set(metadata.carBonusApplicationDeletionPermissionLevel.name, data.carBonusApplicationDeletionPermissionLevel);
					vm.set(metadata.carBonusApplicationModificationPermissionLevel.name, data.carBonusApplicationModificationPermissionLevel);
					vm.set(metadata.dealerModificationPermissionLevel.name, data.dealerModificationPermissionLevel);
					vm.set(metadata.carOrderModificationPermissionLevel.name, data.carOrderModificationPermissionLevel);
					vm.set(metadata.viewExternalBankProductListPermissionLevel.name, data.viewExternalBankProductListPermissionLevel);
					vm.set(metadata.carBonusApplicationRecalculationPermissionLevel.name, data.carBonusApplicationRecalculationPermissionLevel);

					vm.getStore('financingTypeStore').setData(data.availableFinancingTypeList);
					vm.getStore('bankProductStore').setData(data.externalBankProductList);

					if (data.financingData.originalBankProductNumber) {
						vm.set('originalBankProductNumber', Ext.String.format(
							PSAFS.i18n.text._MANUELL_ERFASST___0__,
							data.financingData.originalBankProductNumber
							)
						);
					}

					vm.set('carBonusRecord', data);

					// minimalDiscount might be 0
					if (data.customerContractCarModel && data.customerContractCarModel.minimalDiscount != null) {
						vm.set('minimalDiscount', data.customerContractCarModel.minimalDiscount);
					}

					if (data.dealer && data.dealer.id) {
						vm.set('dealerId', data.dealer.id);
					}

					me.validateField('discountNumberField', '');

					vm.notify();

					data.customerContractSpecialBonusList.forEach(function (bonus) {
						bonusList.push(Ext.create({
							xtype: bonusListContainer.itemXtype,
							checked: bonus.used,
							boxLabel: bonus.text,
							disabled: bonus.customerContractSpecialBonusModificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.DISABLED.name,
							hidden: bonus.customerContractSpecialBonusModificationPermissionLevel === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name
						}))
					});

					if (bonusList) {
						bonusListContainer.removeAll();
						bonusListContainer.add(bonusList);
					}

					var carOrderCombo = me.lookupReference('carOrderCombo');
					if (isCreate) {
						carOrderCombo.validate();
						me.validateExternalCar(BC.utils.RecordUtils.idOf(data.carOrder));
					}

					view.setLoading(false);
				}
			}).done();
	},

	onCarOrderSelect: function (combo, selection) {
		var selectionId = BC.utils.RecordUtils.idOf(selection);
		this.validateExternalCar(selectionId)
	},

	/**
	 * Validate the car bonus application when the bankProductNumber is changed
	 * Note: the orderNumber has to be known
	 * @param {String} bankProductNumber
	 */
	onBankProductNumberChanged: function (bankProductNumber) {
		var orderNumber = BC.utils.RecordUtils.idOf(this.getViewModel().get('carOrderCombo.selection'));
		if (Ext.isEmpty(bankProductNumber) || Ext.isEmpty(orderNumber)) {
			return;
		}
		this.validateExternalCar(orderNumber, bankProductNumber);
	},

	onRecalculate: function () {
		var vm = this.getViewModel();

		this.validateExternalCar(BC.utils.RecordUtils.idOf(vm.get('carBonusRecord.carOrder')), vm.get('financingData.bankProductNumber'), true);
	},

	validateExternalCar: function (orderNumber, bankProductNumber, doBonusValueCheck) {
		var me = this,
			view = this.getView(),
			vm = this.getViewModel(),
			params = {
				carBonusApplicationId: vm.get('dlgCarBonusApplicationId'),
				dealerId: vm.get('carBonusRecord.dealer.id'),
				orderNumber: orderNumber || BC.utils.RecordUtils.idOf(vm.get('carBonusRecord.carOrder')),
				bankProductNumber: bankProductNumber || vm.get('financingData.bankProductNumber'),
				mandantContext: vm.get('mandantContext'),
				customerId: vm.get('customerId'),
				opvData: vm.get('carBonusRecord.opvData')
			}, oldDiscount, oldBonus;

		if (!params.orderNumber
			|| view.getMode() === BC.utils.BehaviorUtils.modes.view
			|| params.orderNumber && params.orderNumber.length < 6
		) {
			return
		}

		vm.set('externalCarValidationPending', true);

		oldDiscount = vm.get('carBonusRecord.discount');
		oldBonus = vm.get('carBonusRecord.bonus');

		view.setLoading();
		BC.utils.RequestUtils
			.ajax({
				url: 'car/validateCarBonusApplication.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/** @type {PSAFS.car.CarBonusApplicationValidationResultOTO} */
				var data = result.data;
				if (result.success && data) {

					if (doBonusValueCheck && data.customerContractCarModel.bonus === oldBonus) {
						data.customerContractCarModel.discount = oldDiscount;
					}

					vm.set('customerContractCarModelLog', JSON.parse(JSON.stringify(data.customerContractCarModel)));

					vm.set('carBonusRecord.externalCar', data.externalCar);
					vm.set('carBonusRecord.customerContractCarModel', data.customerContractCarModel);
					vm.set('isSalesContractDateValid', data.success);

					if (data.customerContractCarModel) {
						vm.set('carBonusRecord.bonus', data.customerContractCarModel.bonus);
						vm.set('carBonusRecord.discount', data.customerContractCarModel.discount);
					}

					if (data.carOrder) {
						vm.set('carBonusRecord.carOrder', data.carOrder);
					}

					if (data.dealer) {
						vm.set('carBonusRecord.dealer', data.dealer);
					}

					vm.notify();

					if (data.externalCar) {


						if (!vm.get('carBonusRecord.salesContractDate')) {
							vm.set('carBonusRecord.salesContractDate', data.externalCar.salesContractDate);
						}

						me.validateHandlerCombo();
					}

					if (data.message) {
						BC.utils.MessageUtils.showMsgBox({
							title: data.message.title,
							msg: data.message.text,
							type: data.message.messageType.id
						}, Ext.emptyFn);
					}

					me.validateField('carOrderCombo', '');
					if (!data.success) {
						me.clearOpvData();
						me.validateField('carOrderCombo', data.message.text);
					}
					if (vm.get('doSaveAfterSuccessfulExternalCarValidation')) {
						vm.set('doSaveAfterSuccessfulExternalCarValidation', false);
						me.onCarBonusDetailSave()
					}

				}
			}).always(
			function () {
				vm.set('externalCarValidationPending', false);
				//view.setLoading.bind(view, false)
				view.setLoading(false);
			})
			.done();
	},

	clearOpvData: function () {
		var vm = this.getViewModel();

		vm.set('carBonusRecord.bonus', null);
		vm.set('carBonusRecord.customerContractUsageType', null);
		vm.set('carBonusRecord.discount', null);
		vm.set('carBonusRecord.lcdvCode', null);
	},

	validateHandlerCombo: function () {
		var handlerCombo = this.getView().down('[fieldLabel="' + PSAFS.i18n.text.dealer.field.label.DEALER + '"]');
		if (handlerCombo) {
			handlerCombo.validate();
		}
	},

	validateField: function (reference, validationMessage) {
		var field = this.getView().lookupReference(reference);
		if (field) {
			field.setValidation(validationMessage); // set field validation message
			field.validate(); // validate field to actually show validationMessag
		}
	},

	onCarBonusDelete: function () {
		var me = this,
			v = me.getView(),
			vm = this.getViewModel(),
			carBonusApplicationId = vm.get('dlgCarBonusApplicationId');

		if (!carBonusApplicationId) {
			return
		}

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT,
			function (choice) {
				if (choice === 'yes') {

					v.setLoading();

					BC.utils.RequestUtils
						.ajax({
							url: 'car/deleteCarBonusApplication.json',
							params: {
								carBonusApplicationId: carBonusApplicationId,
								mandantContext: vm.get('mandantContext')
							},
							context: {
								mandantContext: vm.get('mandantContext')
							}
						})
						.then(function (result) {
							if (result.success) {
								me.getView().up().fireEvent('refresh');
								me.onCarBonusDetailClose();
							}
						}).always(v.setLoading.bind(v, false))
						.done();
				}
			}
		);
	},

	onCarBonusDetailClose: function () {
		this.getView().getConfirmationDialog().hide();
		this.getView().destroy();
	},

	onCarBonusDetailSave: function () {
		var vm = this.getViewModel();
		if (vm.get('externalCarValidationPending')) {
			vm.set('doSaveAfterSuccessfulExternalCarValidation', true);
		}
		if (this.getView().down('bcFormPanel').isValid()) {
			if (Ext.isEmpty(BC.utils.RecordUtils.idOf(this.getViewModel().get('carBonusRecord.customerContractCarModel.id')))) {
				BC.utils.MessageUtils.showWarning(
					Ext.String.format(
						PSAFS.i18n.text.FUR_DAS_MODELL__0__SIND_KEINE_KONDITION_HINTERLEGT_,
						vm.get('carBonusRecord.opvData.lcdvCode') || ''
					),
					vm.get('mandantContext')
				);
				return;
			}
			this.getView().getConfirmationDialog().show();
		}
	},

	onCarBonusDetailCancel: function () {
		var me = this;
		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					if (me.getViewModel().get('carBonusDlgMode') === BC.utils.BehaviorUtils.modes.create) {
						me.getView().destroy();
					} else {
						me.getViewModel().set('carBonusDlgMode', BC.utils.BehaviorUtils.modes.view);
						me.onCarBonusDlgShow(true);
					}
				}
			}, {
				mandantContext: me.getViewModel().get('mandantContext')
			}
		);
	},

	onCustomerContractCarModelSelection: function (combo, record) {
		var vm = this.getViewModel();

		if (record && vm.get('carBonusDlgMode') !== BC.utils.BehaviorUtils.modes.view) {
			var data = record.getData ? record.getData() : record;

			this.validateHandlerCombo();

			vm.set('carBonusRecord.discount', data.discount);
			vm.set('minimalDiscount', data.minimalDiscount);
			vm.set('carBonusRecord.bonus', data.bonus);
			vm.notify();

			var numberField = this.getView().lookupReference('discountNumberField');

			// data.bonus might be 0
			if (data.bonus != null) {
				if (numberField) {
					numberField.setValidation(null);
					numberField.clearInvalid(PSAFS.i18n.text.car.dlg.error.BONUSEMPTY);
					numberField.validate();
				}
			} else {
				if (numberField) {
					numberField.setValidation(PSAFS.i18n.text.car.dlg.error.BONUSEMPTY);
					numberField.markInvalid(PSAFS.i18n.text.car.dlg.error.BONUSEMPTY);
					numberField.validate();
				}
			}
		}
	},

	calculateLogParams: function () {
		var vm = this.getViewModel();

		return {
			exc: true,
			type: "ERROR",
			msg: JSON.stringify({
				systemInfo: PSAFS.utils.SystemInfoUtils.getSystemInfo(),
				carBonusApplicationDetailOTO: vm.get('carBonusApplicationDetailOTOLog'),
				customerContractCarModel: vm.get('customerContractCarModelLog') || vm.get('carBonusApplicationDetailOTOLog.customerContractCarModel'),
				opvCarBonusRecord: vm.get('opvCarBonusRecordLog')
			})
		}
	},

	onDiscountNumberFieldBlur: function (numberField) {
		var me = this;
		numberField = numberField || this.getView().lookupReference('discountNumberField');

		if (numberField.hasFocus && me.lastDiscount === numberField.getValue() || !numberField.isValid()) {
			return
		}

		var v = this.getView(),
			vm = this.getViewModel(),
			params = {
				customerContractCarModelId: vm.get('carBonusRecord.customerContractCarModel.id'),
				discount: numberField.getValue(),
				userContext: vm.get('mandantContext'),
				mandantContext: vm.get('mandantContext')
			};

		if (!params.customerContractCarModelId) {
			BC.utils.RequestUtils
				.ajax({
					url: 'exception/logException.json',
					params: this.calculateLogParams(),
					context: {
						mandantContext: vm.get('mandantContext')
					}
				})
				.then(function () {
				}).always(v.setLoading.bind(v, false))
				.done();

			return;
		}

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'car/calculateCustomerContractCarModelBonus.json',
				params: params,
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success && Ext.isNumber(result.bonus)) {
					vm.set('carBonusRecord.bonus', result.bonus);
					me.lastDiscount = numberField.getValue();
					numberField.setValidation(null);
					numberField.setValue(Ext.util.Format.number(numberField.getValue(), '0.00'));
					numberField.clearInvalid();
					numberField.validate();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	textRenderer: function (value) {
		var text = '';

		if (value) {
			text = value.get ? value.get('text') : value.text;
		}

		return text
	},

	stringRenderer: function (value) {
		if (Ext.isEmpty(value)) {
			value = ''
		}
		return '' + value
	},

	/**
	 *
	 * @return {PSAFS.car.NewCarBonusApplicationITO}
	 */
	createNewCarBonusApplicationITO: function () {
		var vm = this.getViewModel(),
			/** @type PSAFS.car.CarBonusApplicationDetailOTO */
			carBonusRecord = vm.get('carBonusRecord'),
			/** @type PSAFS.car.NewCarBonusApplicationITO */
			r = BC.utils.RecordUtils.getByTOMetadata(carBonusRecord, PSAFS.modelGen.car.NewCarBonusApplicationITOModel.metadata);

		r.customerContractCarModelId = vm.get('carBonusRecord.customerContractCarModel.id');
		r.customerId = vm.get('customerId');
		r.dealerId = vm.get('carBonusRecord.dealer.id');
		r.financingData = BC.utils.RecordUtils.getByTOMetadata(carBonusRecord.financingData, PSAFS.modelGen.car.CarBonusApplicationFinancingDataITOModel.metadata);
		r.orderNumber = BC.utils.RecordUtils.idOf(carBonusRecord.carOrder);
		r['mandantContext'] = vm.get('mandantContext');

		return r;
	},

	/**
	 *
	 * @return {PSAFS.car.ChangedCarBonusApplicationITO}
	 */
	createChangedCarBonusApplicationITO: function () {
		var vm = this.getViewModel(),
			/** @type PSAFS.car.CarBonusApplicationDetailOTO */
			carBonusRecord = vm.get('carBonusRecord'),
			/** @type PSAFS.car.ChangedCarBonusApplicationITO */
			r = BC.utils.RecordUtils.getByTOMetadata(carBonusRecord, PSAFS.modelGen.car.ChangedCarBonusApplicationITOModel.metadata);

		r.changeTimestamp = vm.get('carBonusRecord.changeTimestamp');
		r.customerContractCarModelId = vm.get('carBonusRecord.customerContractCarModel.id');
		r.dealerId = vm.get('carBonusRecord.dealer.id');
		r.financingData = BC.utils.RecordUtils.getByTOMetadata(carBonusRecord.financingData, PSAFS.modelGen.car.CarBonusApplicationFinancingDataITOModel.metadata);
		r.orderNumber = BC.utils.RecordUtils.idOf(carBonusRecord.carOrder);
		r['mandantContext'] = vm.get('mandantContext');

		return r;
	},

	onCarBonusConfirm: function (button) {
		var view = this.getView(),
			vm = this.getViewModel(),
			url, params;

		button.up('bcDialogWindow').hide();  //to prevent double-click - double-save/create

		view.setLoading();

		url = vm.get('dlgCarBonusApplicationId') ? 'car/modifyCarBonusApplication.json' : 'car/createCarBonusApplication.json';
		params = vm.get('dlgCarBonusApplicationId') ? this.createChangedCarBonusApplicationITO() : this.createNewCarBonusApplicationITO();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				method: 'POST',
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					view.up().fireEvent('refresh');
					view.up().fireEvent('dataChanged');
					view.getConfirmationDialog().hide();
					view.destroy();
				}
			}).always(view.getConfirmationDialog().setLoading.bind(view, false))
			.done();
	},

	onCarBonusConfirmCancel: function () {
		this.getView().getConfirmationDialog().hide();
	},

	onEditCarBonus: function () {
		this.getViewModel().set('carBonusDlgMode', BC.utils.BehaviorUtils.modes.edit);
	}

});