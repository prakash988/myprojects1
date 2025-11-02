/**
 * Financial Approval Authorization Rule Dialog Controller
 *
 * @author petr.darbujan
 * @since 07.07.2022
 */
Ext.define('PSAFS.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsFinancialApprovalAuthorizationRuleDialogController',

	requires: [
		'BC.i18n',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.authorization.rule.ChangedFinancialApprovalAuthorizationRuleITOModel',
		'PSAFS.modelGen.finance.approval.authorization.rule.NewFinancialApprovalAuthorizationRuleITOModel'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBuybackRestrictionsITOModel',
		'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleGcrvRestrictionsITOModel',
		'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleVolumeRestrictionsITOModel'
	],

	onRefresh: function () {
		const v = this.getView();

		v.setLoading(true);

		const me = this,
			vm = this.getViewModel(),
			url = (this.isCreate(vm))
				? 'financialApproval/readAuthorizationRuleDetailForNew.json'
				: 'financialApproval/readAuthorizationRuleDetail.json',
			params = (this.isCreate(vm))
				? { authorizationRuleType: vm.get('authorizationRuleDetail.authorizationRuleType') }
				: { authorizationRuleId: vm.get('authorizationRuleId') };

		if (this.isCreate(vm) && Ext.isEmpty(params.authorizationRuleType)) {
			v.setLoading(false);
			return;
		}

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleDetailOTO} */
				const data = result.data;
				const cAuthorizationRuleType = PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationRuleType.constants;

				if (result.success === true && data) {
					Ext.suspendLayouts();
					if (data.authorizationRuleType.id === cAuthorizationRuleType.VOLUME.name) {
						me.getView().down('fieldcontainer[authorizationRuleType=' + cAuthorizationRuleType.VOLUME.name + ']').setHidden(false);
					}
					if (data.authorizationRuleType.id === cAuthorizationRuleType.GCRV.name) {
						Ext.Array.each(me.getView().query('fieldcontainer[authorizationRuleType=' + cAuthorizationRuleType.GCRV.name + ']'), (item) => {
							item.setHidden(false);
						})
					}
					if (data.authorizationRuleType.id === cAuthorizationRuleType.BUYBACK.name) {
						Ext.Array.each(me.getView().query('fieldcontainer[authorizationRuleType=' + cAuthorizationRuleType.BUYBACK.name + ']'), (item) => {
							item.setHidden(false);
						})
					}
					me.getStore('marketStore').loadRawData(data.marketList);
					vm.set('isAuthorizationRuleDetailLoaded', true);
					vm.set('authorizationRuleDetail', data);
					vm.notify();
					me.manageOverlappingWarning(data.overlappingRestrictionList, v);

					Ext.resumeLayouts(true);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleOverlappingRestrictionOTO[]} overlappingRestrictionList
	 * @param {PSAFS.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog} v
	 */
	manageOverlappingWarning: function (overlappingRestrictionList, v) {
		// clear existing warnings
		Ext.Array.each(v.query('psafsAuthorizationRuleOverlappingWarning'), (item) => {
			if (!item.hidden) {
				item.setHidden(true);
				item.setTooltip(null);
			}
		});

		//set new warnings
		let overlappingWarningField;
		if (!Ext.isEmpty(overlappingRestrictionList)) {
			for (let i = 0; i < overlappingRestrictionList.length; i++) {
				overlappingWarningField = v.down('psafsAuthorizationRuleOverlappingWarning[fieldIdent=' + overlappingRestrictionList[i].fieldIdent + ']')
				if (overlappingWarningField) {
					overlappingWarningField.setHidden(false);
					overlappingWarningField.setTooltip(overlappingRestrictionList[i].overlappingAuthorizationRuleNames);
				} else {
					console.warn('The "psafsAuthorizationRuleOverlappingWarning" field wasnt found for fieldIdent=' + overlappingRestrictionList[i].fieldIdent)
				}

			}
		}
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onEdit: function (component, e) {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onCancelEdit: function (component, e) {
		if (this.getViewModel().get('dialogMode') == BC.utils.BehaviorUtils.modes.edit) {
			this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.view);
			this.onRefresh();
		} else {
			this.getView().destroy();
		}
	},

	/**
	 * @param {BC.field.KeyValueCombo} combo
	 * @param {Ext.data.Model/Ext.data.Model[]} record
	 */
	onAuthorizationRuleTypeSelect: function (combo, record) {
		const vm = this.getViewModel();
		if (!vm.get('isAuthorizationRuleDetailLoaded') && this.isCreate(vm)) {
			combo.setModeBehavior(BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			this.onRefresh();
		}
	},

	onSave: function () {
		const v = this.getView();

		v.setLoading(true);

		if (!v.getForm().isValid()) {
			v.setLoading(false);
			return;
		}

		const vm = this.getViewModel(),
			url = (this.isCreate(vm))
				? 'financialApproval/createAuthorizationRule.json'
				: 'financialApproval/modifyAuthorizationRule.json',
			params = (this.isCreate(vm))
				? this.createNewFinancialApprovalAuthorizationRuleITO(vm)
				: this.createChangedFinancialApprovalAuthorizationRuleITO(vm);


		if ((params.buybackRestrictions && Ext.isEmpty(params.buybackRestrictions.commercialCarMandantRestrictionList) && Ext.isEmpty(params.buybackRestrictions.passengerCarMandantRestrictionList)) ||
			(params.gcrvRestrictions && Ext.isEmpty(params.gcrvRestrictions.commercialCarMandantRestrictionList) && Ext.isEmpty(params.gcrvRestrictions.passengerCarMandantRestrictionList)) ||
			(params.volumeRestrictions && Ext.isEmpty(params.volumeRestrictions.commercialCarMandantRestrictionList) && Ext.isEmpty(params.volumeRestrictions.passengerCarMandantRestrictionList))) {
			v.setLoading(false);
			BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialogController.msg.WARNING_MANDANT_IS_MANDATORY)
			return;
		}

		params.forceUpdate = false;

		this.doSave(url, params);

	},

	doSave: function (url, params) {
		const v = this.getView(),
			vm = this.getViewModel(),
			me = this;

		v.setLoading(true);

		if (Ext.isEmpty(params.marketIdList)) {
			BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.msg.MARKET_IS_MANDATORY);
			return;
		}

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleModificationResultOTO} */
				const data = result.data;

				if (result.success === true) {
					if (data.success === false) {
						me.manageOverlappingWarning(data.overlappingRestrictionList, v);
						if (data.message) {
							if (data.message) {
								BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, data.message.text,
									function (choice) {
										if (choice === 'yes') {
											params['forceUpdate'] = true;
											me.doSave(url, params);
										}
									});
							}
						}
					} else {
						if (me.isCreate(vm) && data.success) {
							vm.set('authorizationRuleId', data.financialApprovalAuthorizationRuleId);
						}
						v.fireEvent('datachanged');
						vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
						me.onRefresh();
					}
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @returns {boolean}
	 */
	isCreate: function (vm) {
		return (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create);
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @return {PSAFS.finance.approval.authorization.rule.NewFinancialApprovalAuthorizationRuleITO}
	 */
	createNewFinancialApprovalAuthorizationRuleITO: function (vm) {
		/** @type {PSAFS.finance.approval.authorization.rule.NewFinancialApprovalAuthorizationRuleITO} */
		const r = BC.utils.RecordUtils.getByTOMetadata(vm.get('authorizationRuleDetail'), PSAFS.modelGen.finance.approval.authorization.rule.NewFinancialApprovalAuthorizationRuleITOModel.metadata);
		r.marketIdList = BC.utils.RecordUtils.idsOf(vm.getStore('marketStore').getRange());
		this.populateRestrictions(r, BC.utils.RecordUtils.idOf(r.authorizationRuleType), vm);
		return r;
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @return {PSAFS.finance.approval.authorization.rule.ChangedFinancialApprovalAuthorizationRuleITO}
	 */
	createChangedFinancialApprovalAuthorizationRuleITO: function (vm) {
		/** @type {PSAFS.finance.approval.authorization.rule.ChangedFinancialApprovalAuthorizationRuleITO} */
		const r = BC.utils.RecordUtils.getByTOMetadata(vm.get('authorizationRuleDetail'), PSAFS.modelGen.finance.approval.authorization.rule.ChangedFinancialApprovalAuthorizationRuleITOModel.metadata);
		r.marketIdList = BC.utils.RecordUtils.idsOf(vm.getStore('marketStore').getRange());
		this.populateRestrictions(r, BC.utils.RecordUtils.idOf(vm.get('authorizationRuleDetail.authorizationRuleType')), vm);
		return r;
	},

	/**
	 *
	 * @param {PSAFS.finance.approval.authorization.rule.NewFinancialApprovalAuthorizationRuleITO | PSAFS.finance.approval.authorization.rule.ChangedFinancialApprovalAuthorizationRuleITO| Object} ito
	 * @param {String} authorizationRuleType
	 * @param {Ext.app.ViewModel} vm
	 */
	populateRestrictions: function (ito, authorizationRuleType, vm) {

		switch (authorizationRuleType) {
			case PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationRuleType.constants.VOLUME.name:
				ito.volumeRestrictions = this.createVolumeRestrictionsITO(vm);
				break;
			case PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationRuleType.constants.BUYBACK.name:
				ito.buybackRestrictions = this.createBuybackRestrictionsITO(vm);
				break;
			case PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationRuleType.constants.GCRV.name:
				ito.gcrvRestrictions = this.createGcrvRestrictionsITO(vm);
		}
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @return {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleVolumeRestrictionsITO}
	 */
	createVolumeRestrictionsITO: function (vm) {
		/** @type {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleVolumeRestrictionsITO} */
		const r = {},
			commercialCarMandantRestrictionList = this.getView().down('psafsAuthorizationRuleVolumeMandantRestriction[listType=commercialCarMandantRestrictionList]'),
			passengerCarMandantRestrictionList = this.getView().down('psafsAuthorizationRuleVolumeMandantRestriction[listType=passengerCarMandantRestrictionList]');
		r.commercialCarMandantRestrictionList = commercialCarMandantRestrictionList.getRestrictionITO();
		r.passengerCarMandantRestrictionList = passengerCarMandantRestrictionList.getRestrictionITO();
		return r;
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @return {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBuybackRestrictionsITO}
	 */
	createBuybackRestrictionsITO: function (vm) {
		const v = this.getView();
		/** @type {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBuybackRestrictionsITO} */
		const r = {};

		for (const property in PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBuybackRestrictionsITOModel.metadata) {
			r[property] = v.down('[name=' + property + ']').getRestrictionITO();
		}

		return r;
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @return {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleGcrvRestrictionsITO}
	 */
	createGcrvRestrictionsITO: function (vm) {
		/** @type {PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleGcrvRestrictionsITO} */
		const r = {};


		r.commercialCarMandantRestrictionList = this.getView().down('psafsAuthorizationRuleGcrvMandantRestriction[listType=commercialCarMandantRestrictionList]').getRestrictionITO();
		r.passengerCarMandantRestrictionList = this.getView().down('psafsAuthorizationRuleGcrvMandantRestriction[listType=passengerCarMandantRestrictionList]').getRestrictionITO();

		r.gcrvAmountRestriction = this.getView().down('psafsAuthorizationRuleBigDecimalRestriction[listType=gcrvAmountRestriction]').getRestrictionITO();
		r.gcrvPercentageRestriction = this.getView().down('psafsAuthorizationRuleBigDecimalRestriction[listType=gcrvPercentageRestriction]').getRestrictionITO();
		r.gcrvGapRestriction = this.getView().down('psafsAuthorizationRuleBigDecimalRestriction[listType=gcrvGapRestriction]').getRestrictionITO();
		return r;
	},


	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onMarketListChange: function (component, newValue, oldValue) {
		if (component.hasFocus) {
			const marketIds = BC.utils.RecordUtils.idsOf(newValue);
			this.validateAuthorizationRuleAttributes(marketIds);
		}
	},

	/**
	 * @return {false | Object} validation params of false if the restrictions are invalid
	 */
	areRestrictionsValid: function () {
		const v = this.getView();

		v.setLoading(true);

		const me = this,
			vm = this.getViewModel(),
			params = {
				authorizationRuleId: vm.get('authorizationRuleId'),
				authorizationRuleType: vm.get('authorizationRuleDetail.authorizationRuleType'),
				marketIds: null,
				buybackRestrictions: null,
				gcrvRestrictions: null,
				volumeRestrictions: null,
			};

		this.populateRestrictions(params, BC.utils.RecordUtils.idOf(params.authorizationRuleType), vm);

		if (BC.utils.RecordUtils.idOf(params.authorizationRuleType) === PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationRuleType.constants.BUYBACK.name) {
			if (!this.validateByMetadata(
				params.buybackRestrictions,
				PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBuybackRestrictionsITOModel.metadata
			).isValid) {
				v.setLoading(false);
				return false;
			}
		}
		if (BC.utils.RecordUtils.idOf(params.authorizationRuleType) === PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationRuleType.constants.GCRV.name) {
			if (!this.validateByMetadata(
				params.gcrvRestrictions,
				PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleGcrvRestrictionsITOModel.metadata
			).isValid) {
				v.setLoading(false);
				return false;
			}
		}
		if (BC.utils.RecordUtils.idOf(params.authorizationRuleType) === PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationRuleType.constants.VOLUME.name) {
			if (!this.validateByMetadata(
				params.volumeRestrictions,
				PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleVolumeRestrictionsITOModel.metadata
			).isValid) {
				v.setLoading(false);
				return false;
			}
		}
		v.setLoading(false);
		return params;
	},

	/**
	 * @param {String[]} marketIds
	 */
	validateAuthorizationRuleAttributes: function (marketIds) {
		const v = this.getView();

		v.setLoading(true);

		const me = this,
			vm = this.getViewModel(),
			params = this.areRestrictionsValid();

		params.marketIds = marketIds;

		BC.utils.RequestUtils
			.ajax({
				url: 'financialApproval/validateAuthorizationRuleAttributes.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleValidationResultOTO} */
				const data = result.data;

				if (result.success === true && data) {
					Ext.suspendLayouts();
					vm.set('authorizationRuleDetail.buybackRestrictions', data.buybackRestrictions);
					vm.set('authorizationRuleDetail.gcrvRestrictions', data.gcrvRestrictions);
					vm.set('authorizationRuleDetail.volumeRestrictions', data.volumeRestrictions);

					Ext.resumeLayouts(true);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onDelete: function (component, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		BC.Msg.confirm(
			BC.i18n.text.common.dlg.confirm.TITLE,
			PSAFS.i18n.text.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.DELETE_CONFIRMATION,
			function (button) {
				if (button === 'yes') {

					v.setLoading();

					const params = {
						authorizationRuleId: vm.get('authorizationRuleId'),
						changeTimestamp: vm.get('authorizationRuleDetail.changeTimestamp')
					};

					BC.utils.RequestUtils
						.ajax({
							url: 'financialApproval/deleteAuthorizationRule.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params),
						})
						.then(function (result) {
							if (result.success) {
								v.fireEvent('datachanged');
								v.destroy();
							}
						})
						.always(v.setLoading.bind(v, false))
						.done();
				}
			});
	}

	,


	/**
	 * Validates values of the data object according given TO metadata.
	 *  - supported validations: allowBlank, minLength, maxLength, minValue, maxValue, value-has-to-be-an-object
	 *
	 * @param {Object} o data object that will be validated
	 * @param {Object} metadata containing a transfer object definition
	 * @param {boolean} [stopOnFirstProblem] if TRUE then validation will be stopped on an occurrence of a first problem otherwise whole data object will be validated
	 * @returns {{isValid: boolean, invalidFields: Array}}
	 * @throws an error if param "toMetadataDefinition" is not a TOMetadata definition
	 *         or if the data object doesn't contain property according toMetadataDefinition
	 */
	validateByMetadata: function (o, metadata, stopOnFirstProblem = true) {

		let notifyDevelopmentError = function (msg) {
			if (BC.isDevelopMode) {
				throw 'BC.utils.RecordUtils.validateByTO: ' + msg;
			}

		};

		if (!Ext.isObject(metadata)) {
			notifyDevelopmentError('Attribute "toMetadataDefinition" has to be an object');
		}


		var r = { isValid: false, invalidFields: [] },
			property, propertyName, value;


		for (propertyName in metadata) {
			if (!o.hasOwnProperty(propertyName)) {
				notifyDevelopmentError('Invalid data object: missing property "' + propertyName + '"');
			}
			value = o[propertyName];
			property = metadata[propertyName];

			if (property.hasOwnProperty('allowBlank') && property.allowBlank == false) {

				if (Ext.isEmpty(value)) {
					r.invalidFields.push(property.name);
					if (stopOnFirstProblem) {
						break;
					}
					continue;
				}
			}

			if (property.hasOwnProperty('dataType') && property.dataType && (property.dataType.indexOf('BCi') > -1) && value) {
				if (property.isArray) {
					if (property.hasOwnProperty('model') && property.model) {
						let modelMetadata = Ext.ClassManager.get(property.model).metadata;
						for (let i = 0; i < value.length; i++) {
							if (!this.validateByMetadata(value[i], modelMetadata, stopOnFirstProblem).isValid) {
								r.invalidFields.push(property.name + '[' + i + ']');
								if (stopOnFirstProblem) {
									break;
								}
							}
						}
					}

				} else {
					if (!Ext.isObject(value)) {
						notifyDevelopmentError('Invalid type: property "' + propertyName + '" has to be an object .');
					}
					if (property.hasOwnProperty('model') && property.model) {
						let modelMetadata = Ext.ClassManager.get(property.model).metadata;
						if (!this.validateByMetadata(value, modelMetadata, stopOnFirstProblem).isValid) {
							r.invalidFields.push(property.name);
							if (stopOnFirstProblem) {
								break;
							}
						}
					}
				}
			}

			if (Ext.isObject(value) && value.isModel) {
				//notifyDevelopmentError('Invalid object: property "' + propertyName + '" cannot be a data-model.');
				// auto conversion of the record to the data-object
				o[propertyName] = value = value.getData();
			}

			if (value && property.hasOwnProperty('minLength')) {
				if (value.length < property.minLength) {
					r.invalidFields.push(property.name);
					if (stopOnFirstProblem) {
						break;
					}
					continue;
				}
			}

			if (value && property.hasOwnProperty('maxLength')) {
				if (value.length > property.maxLength) {
					r.invalidFields.push(property.name);
					if (stopOnFirstProblem) {
						break;
					}
					continue;
				}
			}

			if (property.hasOwnProperty('minValue')) {
				if (value < property.minValue) {
					r.invalidFields.push(property.name);
					if (stopOnFirstProblem) {
						break;
					}
					continue;
				}
			}

			if (property.hasOwnProperty('maxValue')) {
				if (value > property.maxValue) {
					r.invalidFields.push(property.name);
					if (stopOnFirstProblem) {
						break;
					}
				}
			}
		}

		if (r.invalidFields.length == 0) {
			r.isValid = true
		}
		return r;
	}

});