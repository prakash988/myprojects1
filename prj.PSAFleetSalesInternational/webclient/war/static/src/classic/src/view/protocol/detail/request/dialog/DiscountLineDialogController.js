/**
 * Discount Line Dialog Controller
 *
 * @author priyanka.khatawate
 * @since 07-12-2020
 */
Ext.define('PSAFS.view.protocol.detail.request.dialog.DiscountLineDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsDiscountLineDialogController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'Ext.util.Format',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.request.ProtocolRequestCarModelITOModel'
	],

	uses: [
		'BC.utils.MessageUtils'
	],

	discountRenderer: function (value) {
		if (value) {
			return Ext.util.Format.number(value, '0.00 %');
		}
		return value
	},

	currentLineStatusRenderer: function (value) {
		if (value) {
			if (Ext.isObject(value)) {
				return value.text
			} else {
				return value
			}
		}
		return value;
	},

	/**
	 * @param protocolRequestCarModelId
	 */
	onRefresh: function (protocolRequestCarModelId = null) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {};

		if (protocolRequestCarModelId) {
			params.protocolRequestCarModelId = protocolRequestCarModelId;
			params.protocolRequestCarModel = null;
			vm.set('conflictSolutionType', null);
		} else {
			const data = vm.get('ProtocolRequestCarModelDetailData'),
				/** @type {PSAFS.protocol.request.ProtocolRequestCarModelITO} */
				ito = BC.utils.RecordUtils.getByTOMetadata(data, PSAFS.modelGen.protocol.request.ProtocolRequestCarModelITOModel.metadata);

			params.protocolRequestCarModelId = ito.protocolRequestCarModelId;
			params.protocolRequestCarModel = ito;

			ito.conflictSolutionType = vm.get('conflictSolutionType');

			//the validUntil has to be converted to String because it is sent to server as composite
			if (Ext.isDate(ito.validUntil)) {
				ito.validUntil = Ext.Date.format(data.validUntil, BC.utils.DateUtils.formats.SERVER);
			}
			if (Ext.isDate(ito.validSince)) {
				ito.validSince = Ext.Date.format(data.validSince, BC.utils.DateUtils.formats.SERVER);
			}
		}


		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/readProtocolRequestCarModelDetail.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				Ext.suspendLayouts();
				/** @type {PSAFS.protocol.request.ProtocolRequestCarModelDetailOTO} */
				const data = result.data;
				if (result.success) {

					data.validSince = data.validSince ? Ext.Date.parse(data.validSince, BC.utils.DateUtils.formats.SERVER, true) : data.validSince;
					data.validUntil = data.validUntil ? Ext.Date.parse(data.validUntil, BC.utils.DateUtils.formats.SERVER, true) : data.validUntil;


					me.getStore('availableStateListStore').loadRawData(data.availableStateList);
					vm.set('ProtocolRequestCarModelDetailData', data);

					if (BC.utils.BehaviorUtils.isEnabled(data.validSincePermissionLevel)) {
						v.lookupReference('validSinceField').setDisabled(!data.validSinceManual);
					} else {
						v.lookupReference('validSinceField').setDisabled(true);
					}

					if (data.validUntilWarning === true) {
						v.lookupReference('validUntilReference').markInvalid(true);
					}
					if (data.requestedCarCountWarning === true) {
						v.lookupReference('carCountRequired').markInvalid(true);
					}
					if (data.systemInfo) {
						if (data.systemInfo.systemInfoWarning === true) {
							v.lookupReference('systemInfoBoxReference').setBorder(true);
						} else {
							v.lookupReference('systemInfoBoxReference').setBorder(false);
						}
						vm.set('conflictSolutionType', BC.utils.RecordUtils.idOf(data.systemInfo.conflictSolutionType));
						v.lookupReference('conflictSolutionTypeRadioGroup').setValue(data.systemInfo.conflictSolutionType);

					}
				}
				Ext.resumeLayouts();
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	requestedDiscountChange: function (cmp, value) {
		if (cmp.hasFocus === true && cmp.isValid()) {
			this.getViewModel().set('ProtocolRequestCarModelDetailData.requestedDiscount', value);
			this.onRefresh();
		}
	},

	requestedDiscountTypeChange: function (cmp, value) {
		if (cmp.hasFocus === true && cmp.isValid()) {
			this.getViewModel().set('ProtocolRequestCarModelDetailData.requestedDiscountType', value);
			this.onRefresh();
		}
	},

	requestedCarCountChange: function (cmp, value) {
		if (cmp.hasFocus === true && cmp.isValid()) {
			this.getViewModel().set('ProtocolRequestCarModelDetailData.requestedCarCount', value);
			this.onRefresh();
		}
	},

	requestedDealerRestMarginAmountChange: function (cmp, value) {
		if (cmp.hasFocus === true && cmp.isValid()) {
			this.getViewModel().set('ProtocolRequestCarModelDetailData.requestedDealerRestMarginAmount', value);
			if (value !== null) {
				this.getViewModel().set('ProtocolRequestCarModelDetailData.requestedDealerRestMargin', null);
			}
			this.onRefresh();
		}
	},

	requestedDealerRestMarginChange: function (cmp, value) {
		if (cmp.hasFocus === true && cmp.isValid()) {
			this.getViewModel().set('ProtocolRequestCarModelDetailData.requestedDealerRestMargin', value);
			if (value !== null) {
				this.getViewModel().set('ProtocolRequestCarModelDetailData.requestedDealerRestMarginAmount', null);
			}
			this.onRefresh();
		}
	},

	/**
	 * @param {Ext.form.field.Date} field
	 * @param {Object} value
	 */
	validSinceSelected: function (field, value) {
		if (value && (field.hasFocus === true || (field.picker && field.picker.hasFocus))) {
			const vm = this.getViewModel();
			if (vm.get('ProtocolRequestCarModelDetailData.validSince') !== value) {
				vm.set('ProtocolRequestCarModelDetailData.validSince', value);
				this.onRefresh();
			}
		}
	},

	/**
	 *
	 * @param {Ext.form.field.Date} cmp
	 * @param {Date} value
	 */
	validUntilSelected: function (field, value) {
		if (value && (field.hasFocus === true || (field.picker && field.picker.hasFocus))) {
			const vm = this.getViewModel();
			if (vm.get('ProtocolRequestCarModelDetailData.validUntil') !== value) {
				vm.set('ProtocolRequestCarModelDetailData.validUntil', value);
				this.onRefresh();
			}
		}
	},

	onStateSelect: function (field, value) {
		if (field.hasFocus || (field.picker && field.picker.hasFocus)) {
			if (value) {
				/* HPTASK simon.kohout 07.07.2023 11:49 why is this needed? available data are r */
				//		this.getViewModel().set('ProtocolRequestCarModelDetailData.availableStateList', value.data.id);
				const vm = this.getViewModel(),
					state = BC.utils.RecordUtils.idOf(value);
				vm.set('ProtocolRequestCarModelDetailData.state', state)
				this.onRefresh();
			}
		}
	},

	onRadioChange: function (cmp, checked) {
		/** @type {PSAFS.protocol.request.ProtocolRequestCarModelSystemInfoOTO} */
		if (checked === true && cmp.hasFocus) {
			this.getViewModel().set('conflictSolutionType', cmp.inputValue);
			this.onRefresh();
		}
	},

	onOk: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			record = vm.get('ProtocolRequestCarModelDetailData'),
			ito = BC.utils.RecordUtils.getByTOMetadata(record, PSAFS.modelGen.protocol.request.ProtocolRequestCarModelITOModel.metadata),
			params = ito,
			url = 'protocolRequest/modifyProtocolRequestCarModelData.json';


		params.conflictSolutionType = (record.systemInfo && BC.EnumMetadata.permissionLevel.constants.ENABLED.name === record.systemInfo.conflictSolutionTypePermissionLevel)
			? vm.get('conflictSolutionType')
			: null;

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/** @type {PSAFS.protocol.request.ProtocolRequestCarModelModificationResultOTO} */
				const data = result.data;
				if (result.success) {
					if (v.hasListener('dialogdatachanged')) {
						v.fireEvent('dialogdatachanged', data);
					}
					v.hide();
					vm.set('ProtocolRequestCarModelDetailData', null);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onClose: function () {
		this.getViewModel().set('ProtocolRequestCarModelDetailData', null);
		this.getView().hide();
	},

	/**
	 * @param {Ext.button.Button} button
	 * @param {Boolean} pressed
	 */
	onValidSinceToggle: function (button, pressed) {
		const vm = this.getViewModel();

		/** @type {PSAFS.protocol.request.ProtocolRequestCarModelDetailOTO}*/
		const carModelDetail = vm.get('ProtocolRequestCarModelDetailData')

		if (!carModelDetail || !BC.utils.BehaviorUtils.isEnabled(carModelDetail.validSincePermissionLevel)) {
			return;
		}

		const validSinceDateField = button.up().down('bcDateField');

		if (pressed) {
			if (button.hasFocus) {
				BC.Msg.confirm(
					BC.i18n.text.common.dlg.confirm.TITLE,
					PSAFS.i18n.text.WARNING__MODIFYING_THE__VALID_FROM__DATE_OF_A_CHANGE_REQUEST_DISCOUNT_LINE_MAY_LEAD_TO_INCONSISTENCIES__DO_YOU_REALLY_WANT_TO_PROCEED_,
					function (buttonId) {
						if (buttonId === 'yes') {
							carModelDetail.validSinceManual = pressed;
							validSinceDateField.setDisabled(false);
						} else {
							button.setPressed(false);
						}
					});
			} else {
				(carModelDetail.validSincePermissionLevel === 'ENABLED')
					? validSinceDateField.setDisabled(false)
					: validSinceDateField.setDisabled(true);
			}
		} else {
			if (carModelDetail.validSinceManual === true) {
				carModelDetail.validSinceManual = false;
				validSinceDateField.setDisabled(true);
				this.onRefresh();
			}
		}
	}

});
