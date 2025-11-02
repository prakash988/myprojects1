/**
 * Customer Car Bonus Application Detail Dialog
 *
 * @author adam.dressler
 * @since 15.02.2018
 */
Ext.define('PSAFS.view.customer.carbonus.utils.CustomerCarBonusApplicationDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerCarBonusApplicationDetailDialog',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.NumberField',
		'BC.component.form.TextField',
		'BC.component.grid.GridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.form.FormDisplayField',
		'PSAFS.i18n',
		'PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel',
		'PSAFS.modelGen.car.ExternalCarInfoOTOModel',
		'PSAFS.modelGen.system.ExternalBankProductOTOModel',
		'PSAFS.view.customer.carbonus.utils.CarBonusConfirmationDialog',
		'PSAFS.view.customer.carbonus.utils.CustomerCarBonusApplicationDetailDialogController',
		'PSAFS.view.customer.carbonus.utils.CustomerCarBonusApplicationDetailDialogViewModel',
		'PSAFS.view.customer.carbonus.utils.CustomerCarBonusFinancingData'
	],

	uses: [
		'BC.utils.ComponentConstants'
	],

	title: PSAFS.i18n.text.car.title.CARBONUSAPPLICATION,

	viewModel: { type: 'psafsCustomerCarBonusApplicationDetailDialogViewModel' },
	controller: 'psafsCustomerCarBonusApplicationDetailDialogController',

	listeners: {
		show: 'onCarBonusDlgShow'
	},

	lazyItems: [{ xtype: "psafsCarBonusConfirmationDialog", lazyConfigName: 'confirmationDialog' }],

	modal: true,
	modeHolder: true,

	height: 685,
	bind: {
		mode: '{carBonusDlgMode}',
		height: '{applicationDialogHeight}'
	},

	// constrain: true config is not a a root cause of dialog not being centered on show, it works fine on other place
	// constrain: true,

	width: 920,

	layout: 'fit',

	validateOnShow: true,

	form: {
		xtype: 'bcFormPanel',
		flex: 1,
		markEditableFields: true,
		bindToRecord: 'carBonusRecord',
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bbar: [
			PSAFS.component.Button.createButtonGenerate({
				handler: 'onRecalculate',
				text: PSAFS.i18n.text.car.field.label.RECALCULATE,
				bind: {
					modeBehavior: '{recalculatePermission}'
				}
			}),
			PSAFS.component.Button.createButtonDelete({
				handler: 'onCarBonusDelete',
				bind: {
					modeBehavior: '{carBonusDeletePermission}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEditCarBonus',
				bind: {
					modeBehavior: '{carBonusEditPermission}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onCarBonusDetailSave',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCarBonusDetailCancel',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCarBonusDetailClose'
			})
		],
		items: [
			{
				xtype: 'bcKeyValueCombo',
				labelWidth: 145,
				fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALER,
				metadata: PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.dealer,
				minChars: 3,
				queryParam: 'query',
				modeBehavior: null,
				defaultBindProperty: 'selection',
				hideTrigger: true,
				forceSelection: true,
				bind: {
					modeBehavior: '{dealerComboModeBehavior}',
					store: '{dealerComboStore}'
				},
				listeners: {
					render: function (combo) {
						combo.addAfterListener('blur', function () {
							if (combo.inputEl && !combo.inputEl.getValue()) {
								combo.setSelection(null);
								combo.setValue(null);
							}
						});
					}
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.car.field.label.ORDER_DIALOG,
				labelWidth: 145,
				reference: 'carOrderCombo',
				bindOn: 'both',
				queryParam: 'searchPattern',
				required: true,
				allowBlank: true,
				hideTrigger: true,
				queryCaching: false,
				forceSelection: true,
				metadata: PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.carOrder,
				emptyText: PSAFS.i18n.text.dealer.field.emptyText.ORDER_NR_FGN_REQUIRED,
				disabled: true,
				bind: {
					modeBehavior: '{carOrderPermission}',
					store: '{carBonusApplicationOrdersStore}'
				},
				listeners: {
					render: function (combo) {
						combo.addAfterListener('blur', function () {
							if (combo.inputEl && !combo.inputEl.getValue()) {
								combo.setSelection(null);
								combo.setValue(null);
							}
						});
					},
					select: 'onCarOrderSelect',
					validitychange: function (combo, isValid) {
						if (!isValid && !combo.getSelection()) {
							combo.suspendEvent('validitychange');
							combo.setSelection(null);
							combo.setValue(null);
							combo.setValidation('');
							combo.setValidation(null);
							combo.setValidation(combo.emptyText);

							combo.validate();
							var vm = combo.lookupViewModel();

							vm.set('carBonusRecord.customerContractCarModel', null);
							vm.set('carBonusRecord.discount', null);
							vm.set('carBonusRecord.bonus', null);
							vm.set('carBonusRecord.employeeCertificateNumber', null);
							vm.set('carBonusRecord.carOrder', null);
							vm.notify();
							combo.resumeEvent('validitychange');
						}
					}
				}
			},
			{
				xtype: 'container',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				items: [
					{
						// left side
						xtype: 'container',
						flex: 3,
						items: [
							{
								xtype: 'container',
								width: '100%',
								items: [
									{
										xtype: 'fieldset',
										title: '<strong>' + PSAFS.i18n.text.carBonus.fieldset.title.ORDER_DATA + '</strong>',
										height: 184,
										layout: {
											type: 'vbox',
											align: 'stretch'
										},
										defaults: {
											labelWidth: 145,
											modeBehavior: null,
											disabled: true
										},
										items: [
											{
												xtype: 'bcDisplayField',
												fieldLabel: PSAFS.i18n.text.car.field.label.CARMODELNAME,
												metadata: PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.customerContractCarModel,
												disabled: true,
												tooltip: true,
												renderer: function (value) {
													this.setTooltip(value ? value.text : '');
													return value ? value.text : ''
												},
												listeners: {
													change: 'onCustomerContractCarModelSelection'
												}
											},
											{
												xtype: 'bcNumberField',
												fieldLabel: PSAFS.i18n.text.car.dlg.field.label.DISCOUNT,
												metadata: PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.discount,
												format: BC.utils.ComponentConstants.numberFormat.decimal,
												reference: 'discountNumberField',
												bindOn: 'both',
												maskRe: new RegExp("[0-9.]+"),
												bind: {
													disabled: '{discountFieldDisabled}',
													minValue: '{minimalDiscount}'
												},
												listeners: {
													blur: 'onDiscountNumberFieldBlur'
												},
												decimals: 2,
												minValue: 0.01,
												maxValue: 100
											},
											{
												xtype: 'bcNumberField',
												fieldLabel: PSAFS.i18n.text.car.dlg.field.label.BONUS,
												metadata: PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.bonus,
												minValue: 0,
												maxValue: 100,
												listeners: {
													change: function (el) {
														el.setValue(Ext.util.Format.number(el.getValue(), '0.00'))
													}
												}
											},
											{
												xtype: 'bcTextField',
												fieldLabel: PSAFS.i18n.text.car.dlg.field.label.EMPLOYEECERTIFICATENUMBER,
												metadata: PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.employeeCertificateNumber,
												bind: {
													disabled: '{customerContractCarModelComboDisabled}'
												}
											}
										]
									},
									{
										xtype: 'fieldset',
										title: '<strong>' + PSAFS.i18n.text.car.dlg.title.EXTERNALCAR + '</strong>',
										height: 250,
										layout: {
											type: 'vbox',
											align: 'stretch'
										},
										defaults: {
											labelWidth: 160,
											isFormField: false,
											modeBehavior: null,
											disabled: true
										},
										items: [
											{
												xtype: 'psafsFormDisplayField',
												fieldLabel: PSAFS.i18n.text.car.dlg.field.label.ORDERNUMBER,
												bind: {
													value: '{carBonusRecord.' +
														PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.externalCar.name + '.' +
														PSAFS.modelGen.car.ExternalCarInfoOTOModel.metadata.orderNumber.name + '}'
												}
											},
											{
												xtype: 'psafsFormDisplayField',
												fieldLabel: PSAFS.i18n.text.car.dlg.field.label.VIN,
												bind: {
													value: '{carBonusRecord.' +
														PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.externalCar.name + '.' +
														PSAFS.modelGen.car.ExternalCarInfoOTOModel.metadata.vin.name + '}'
												}
											},
											{
												xtype: 'psafsFormDisplayField',
												fieldLabel: PSAFS.i18n.text.car.dlg.field.label.MODELL,
												bind: {
													value: '{carBonusRecord.' +
														PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.externalCar.name + '.' +
														PSAFS.modelGen.car.ExternalCarInfoOTOModel.metadata.carModelVersion.name + '}'
												}
											},
											{
												xtype: 'psafsFormDisplayField',
												fieldLabel: PSAFS.i18n.text.car.dlg.field.label.MODELL_CODE,
												bind: {
													value: '{carBonusRecord.' +
														PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.externalCar.name + '.' +
														PSAFS.modelGen.car.ExternalCarInfoOTOModel.metadata.lcdvCode.name + '}'
												}
											},
											{
												xtype: 'psafsFormDisplayField',
												fieldLabel: PSAFS.i18n.text.car.dlg.field.label.CUSTOMER_CONTRACT_USAGE_TYPE,
												bind: {
													value: '{carBonusRecord.' +
														PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.externalCar.name + '.' +
														PSAFS.modelGen.car.ExternalCarInfoOTOModel.metadata.customerContractUsageType.name + '}'
												}
											},
											{
												xtype: 'psafsFormDisplayField',
												fieldLabel: PSAFS.i18n.text.car.field.label.SALESCONTRACTDATUM,
												renderer: BC.utils.DateUtils.dateRenderer(),
												bind: {
													value: '{carBonusRecord.' +
														PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.externalCar.name + '.' +
														PSAFS.modelGen.car.ExternalCarInfoOTOModel.metadata.salesContractDate.name + '}'
												}
											},
											{
												xtype: 'psafsFormDisplayField',
												fieldLabel: PSAFS.i18n.text.car.field.label.EXTERNALREGISTRATIONDATE,
												renderer: BC.utils.DateUtils.dateRenderer(),
												bind: {
													value: '{carBonusRecord.' +
														PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.externalCar.name + '.' +
														PSAFS.modelGen.car.ExternalCarInfoOTOModel.metadata.registrationDate.name + '}'
												}
											},
											{
												xtype: 'psafsFormDisplayField',
												fieldLabel: PSAFS.i18n.text.car.field.label.EXTERNALLICENCEPLATE,
												bind: {
													value: '{carBonusRecord.' +
														PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.externalCar.name + '.' +
														PSAFS.modelGen.car.ExternalCarInfoOTOModel.metadata.licencePlate.name + '}'
												}
											}
										]
									}
								]
							}
						]
					},
					{ // right side
						xtype: 'container',
						flex: 4,
						margin: '0 0 0 17',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						items: [
							{
								xtype: 'psafsCustomerCarBonusFinancingData',
								bind: {
									financingData: '{carBonusRecord.financingData}'
								},
								listeners: {
									bankproductnumberchanged: 'onBankProductNumberChanged'
								}
							},
							{
								xtype: 'fieldset',
								title: '<strong>' + PSAFS.i18n.text.car.dlg.title.SPECIALBONUS + '</strong>',
								height: 120,
								hidden: true,
								scrollable: true,
								bind: {
									hidden: '{isCustomerSpecialBonusHidden}',
									height: '{bonusListContainerHeight}'
								},
								items: [
									{
										html: PSAFS.i18n.text.car.dlg.text.NOAVAILABLESPECIALBONUS,
										hidden: true,
										bind: {
											hidden: '{carBonusRecord.customerContractSpecialBonusList.length}'
										}
									},
									{
										xtype: 'container',
										reference: 'bonusListContainer',
										itemXtype: 'bcCheckBox',
										defaults: {
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
										},
										items: []
									}
								]
							},
							{
								xtype: 'fieldset',
								title: '<strong>' + PSAFS.i18n.text.carBonus.fieldset.title.ORDER_DATA1 + '</strong>',

								hidden: true,
								bind: {
									behavior: '{externalBankProductListPermission}'
								},
								height: 120,
								items: [
									{
										xtype: 'bcGridPanel',
										scrollable: true,
										height: 92,
										bind: {
											store: '{bankProductStore}'
										},

										columns: function () {
											var metaData = PSAFS.modelGen.system.ExternalBankProductOTOModel.metadata,
												getCol = BC.utils.ClassicGridUtils.getColumnByType;

											return [
												getCol({
													text: PSAFS.i18n.text.bank.field.BANKPRODUCTNUMBER,
													tooltip: PSAFS.i18n.text.bank.field.BANKPRODUCTNUMBER,
													width: 90,
													metadata: metaData.bankProductNumber,
													cellTooltip: true
												}),
												getCol({
													text: PSAFS.i18n.text.bank.field.CUSTOMERCONTRACTUSAGETYPES,
													tooltip: PSAFS.i18n.text.bank.field.CUSTOMERCONTRACTUSAGETYPES,
													metadata: metaData.customerContractUsageTypes,
													width: 90,
													cellTooltip: true
												}),
												getCol({
													text: PSAFS.i18n.text.bank.field.KAMPAGNE,
													tooltip: PSAFS.i18n.text.bank.field.KAMPAGNE,
													metadata: metaData.campaignName,
													flex: 1,
													cellTooltip: true
												}),
												getCol({
													text: PSAFS.i18n.text.bank.field.VERTRIEBSANTEIL,
													tooltip: PSAFS.i18n.text.bank.field.VERTRIEBSANTEIL,
													metadata: metaData.amount,
													width: 80,
													cellTooltip: true
												}),
												getCol({
													text: PSAFS.i18n.text.bank.field.ABRECHNUNGSDATUM,
													tooltip: PSAFS.i18n.text.bank.field.ABRECHNUNGSDATUM,
													metadata: metaData.invoiceDate,
													width: 80,
													cellTooltip: true
												})
											]
										}
									}
								]
							}
						]
					}
				]
			},
			{
				xtype: 'fieldset',
				title: '<strong>' + PSAFS.i18n.text.car.dlg.title.CARBONUSSTATUS + '</strong>',
				layout: 'hbox',
				items: [
					{
						xtype: 'container',
						padding: '0 20 0 0',
						items: [
							{
								xtype: 'bcDisplayField',
								fieldLabel: PSAFS.i18n.text.car.dlg.field.STATUS,
								metadata: PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.applicationState,
								renderer: function (value) {
									if (value && value.text) {
										return value.text
									}
								}
							},
							{
								xtype: 'bcDisplayField',
								fieldLabel: PSAFS.i18n.text.car.dlg.field.label.DELETEBYUSERNAME,
								metadata: PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.deletedByUserName
							}
						]
					},
					{
						xtype: 'container',
						items: [
							{
								xtype: 'bcDisplayField',
								fieldLabel: PSAFS.i18n.text.car.dlg.field.FAULTS,
								metadata: PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.applicationFaults,
								tooltip: true
							},
							{
								xtype: 'bcDisplayField',
								flex: 1,
								fieldLabel: PSAFS.i18n.text.car.dlg.field.label.DELETEAT,
								metadata: PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.deletedAt
							}
						]
					}
				]
			}
		]
	}
});
