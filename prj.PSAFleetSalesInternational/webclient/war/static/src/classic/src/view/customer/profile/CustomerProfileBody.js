/**
 * Customer Profile Body
 * - included into {@link PSAFS.view.customer.profile.CustomerProfileSubTab}
 *
 * @author petr.darbujan
 * @since 05.03.2018
 */
Ext.define('PSAFS.view.customer.profile.CustomerProfileBody', {
	extend: 'PSAFS.component.form.FormPanel',
	alias: 'widget.psafsCustomerProfileBody',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.CheckBox',
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.NumberField',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.form.TextArea',
		'BC.component.grid.GridPanel',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.grid.column.Column',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.util.Format',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemOTOModel',
		'PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel',
		'PSAFS.modelGen.customer.CustomerProfileDataOTOModel',
		'PSAFS.modelGen.customer.CustomerScoringItemOTOModel',
		'PSAFS.view.customer.profile.CustomerProfileBodyController',
		'PSAFS.view.customer.profile.CustomerProfileBodyViewModel',
		'PSAFS.view.customer.profile.scoringInfo.CustomerScoringInfo'
	],

	lazyItems: [
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'leaserGridNewDialogWindow',
			title: PSAFS.i18n.text.customer.profile.carPoolProfileLeaserGrid.dialog.TITLE,
			closable: false,
			constrain: true,
			modal: true,
			width: 500,
			listeners: {
				show: function () {
					//PDA: There is a systematic problem: this dialogForm is located as child of another form
					// -> hack: we disable all dialog's form fields to be parent form valid   (on dialog show: we have to enable them)
					const fields = this.getForm().getForm().getFields();
					fields.each(function (field) {
						field.setDisabled(false);
					});
				}
			},
			//renderTo: Ext.getBody(),
			form: {
				xtype: 'bcFormPanel',
				bindToRecord: 'carPoolProfileLeaserSelectionDialog',
				markEditableFields: true,
				bbar: [
					'->',
					PSAFS.component.Button.createButtonSave({
						handler: 'onLeaserGridNewDialogSave',
						formBind: true,
						modeBehavior: null
					}),
					PSAFS.component.Button.createButtonClose({
						handler: 'onLeaserGridNewDialogClose',
						modeBehavior: null
					})
				],
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				defaults: {
					margin: '5 0 0 0',
					labelWidth: 120,
					width: 360
				},
				items: [
					{
						xtype: 'bcKeyValueCombo',
						fieldLabel: PSAFS.i18n.text.customer.profile.carPoolProfileLeaserGrid.dialog.label.LEASERLEGALNAME,
						hideTrigger: true,
						editable: true,
						forceSelection: true,
						minChars: 3,
						metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemOTOModel.metadata.leaser,
						queryParam: 'query',
						queryCaching: false,
						listeners: {
							change: 'onLeaserLegalNameChange'
						},
						bind: {
							store: '{leaserLegalNameStore}',
							selection: '{leaserLegalNameDialogSelect}'
						}
					},
					{
						xtype: 'bcKeyValueCombo',
						fieldLabel: PSAFS.i18n.text.customer.profile.carPoolProfileLeaserGrid.dialog.label.LEASERPERSONNAME,
						hideTrigger: true,
						editable: true,
						forceSelection: true,
						minChars: 3,
						metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemOTOModel.metadata.leaserPerson,
						queryParam: 'query',
						queryCaching: false,
						bind: {
							store: '{leaserPersonNameStore}',
							selection: '{leaserPersonNameDialogSelect}',
							disabled: '{!leaserLegalNameDialogSelect}'
						}
					},
					{
						xtype: 'bcNumberField',
						fieldLabel: PSAFS.i18n.text.customer.profile.carPoolProfileLeaserGrid.dialog.label.CARCOUNT,
						metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemOTOModel.metadata.carCount
					}
				]
			}
		}
	],

	viewModel: { type: 'psafsCustomerProfileBodyViewModel' },
	controller: /*  */ 'psafsCustomerProfileBodyController',

	listeners: {
		render: function () {
			this.validate();
		}
	},
	markEditableFields: true,
	cls: 'topPaddingZero',
	autoScroll: true,
	bind: {
		fieldDescriptorList: '{fieldDescriptorList}'
	},

	layout: {
		type: 'hbox',
		align: 'stretch'
	},


	items: [
		{
			xtype: 'fieldset',
			title: '<strong>' + PSAFS.i18n.text.customer.profile.title.CUSTOMERPROFILE + '</strong>',
			// minHeight: 360,
			width: 250,
			margin: '0 20 0 0',
			layout: {
				type: 'vbox'
			},
			defaults: {
				labelWidth: 140,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			hidden: true,
			bind: {
				permissionLevel: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.customerProfileSectionPermissionLevel.name + '}'
			},
			items: [
				{
					xtype: 'bcDateField',
					fieldLabel: PSAFS.i18n.text.customer.field.label.FIRST_CONTACT_DATE,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.firstContactDate,
					bind: {
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.firstContactDate.name + '}',
						permissionLevel: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.firstContactDateFieldPermissionLevel.name + '}',
					},
					width: 270
				},
				{
					xtype: 'bcNumberField',
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.TURNOVER,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.nationalTurnover,
					bind: {
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.nationalTurnover.name + '}',
						permissionLevel: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.nationalTurnoverFieldPermissionLevel.name + '}',
					},
					width: 270
				},
				{
					xtype: 'bcNumberField',
					minValue: 0,
					fieldLabel: PSAFS.i18n.text.customer.profile.field.label.EMPLOYEECOUNT,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.employeeCount,
					width: 270,
					bind: {
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.employeeCount.name + '}',
						permissionLevel: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.employeeCountFieldPermissionLevel.name + '}',
					}
				},
				{
					xtype: 'bcCheckBox',
					fieldLabel: PSAFS.i18n.text.customer.field.label.PSA_SUPPLIER,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.isPsaSupplierFieldPermissionLevel,
					bind: {
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.psaSupplier.name + '}',
						permissionLevel: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.isPsaSupplierFieldPermissionLevel.name + '}',
					}
				},
				{
					xtype: 'bcNumberField',
					fieldLabel: PSAFS.i18n.text.customer.field.label.SUPPLIER_TURNOVER,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.supplierTurnover,
					bind: {
						value: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.supplierTurnover.name + '}',
						permissionLevel: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.supplierTurnoverFieldPermissionLevel.name + '}',
					},
					width: 270
				},
				{ xtype: 'box', flex: 1 },
				{
					xtype: 'bcKeyValueCombo',
					fieldLabel: PSAFS.i18n.text.customer.field.label.CURRENCY,
					metadata: PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.currency,
					editable: false,
					bind: {
						store: '{customerCurrencyStore}',
						selection: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.currency.name + '}',
						permissionLevel: '{customerProfileData.' + PSAFS.modelGen.customer.CustomerProfileDataOTOModel.metadata.currencyFieldPermissionLevel.name + '}',
					},
					width: 210,
				},
				{ xtype: 'box', flex: 1 }
			]
		},
		{
			xtype: 'fieldset',
			title: '<strong>' + PSAFS.i18n.text.customer.profile.title.FLEET_POOL_PROFILE + '</strong>',
			layout: {
				type: 'hbox'
			},
			defaults: {
				margin: '0'
			},
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'vbox'
					},
					width: 655,
					items: [
						{
							xtype: 'box',
							bind: {
								html: '{customerVehicleChangeInfo}'
							}
						},
						{
							xtype: 'bcGridPanel',
							reference: 'carPoolGrid',
							sortable: false,
							sortableColumns: false,
							enableColumnMove: false,
							enableColumnResize: false,

							style: 'border: 1px solid #ccccce',
							bind: {
								store: '{vehicleSegmentStore}'
							},
							plugins: [{
								ptype: 'bcCellEditingPlugin',
								clicksToEdit: 1,
								listeners: {
									beforeedit: 'onBeforeCellEdit',
									edit: 'onCellEdit'
								}
							}],
							height: 300,
							width: 655,
							margin: '5 0 0 0',
							columns: [  //columns will added dynamically (configuration is on server side)
								{  //this column has to be here to locking functionality worded well otherwise Ext.grid fails
									text: PSAFS.i18n.text.customer.field.label.SEGMENT,
									menuDisabled: true,
									locked: true,
								}]

						},
						{
							xtype: 'fieldcontainer',
							reference: 'totalVehicleCountContainer',
							labelWidth: 110,
							width: 650,
							height: 34,
							fieldLabel: PSAFS.i18n.text.customer.profile.field.label.DETAILED_FLEET_VOLUME,
							margin: '15 0 0 0',
							layout: 'hbox',
							scrollable: {
								x: false,
								scrollbars: false
							},
							defaults: {
								width: 86,
								margin: '0 0 0 2',
								fieldStyle: 'text-align:center;'
							}
						},
						{
							xtype: 'fieldcontainer',
							reference: 'estimatedCarCountContainer',
							labelWidth: 110,
							width: 650,
							height: 34,
							fieldLabel: PSAFS.i18n.text.customer.profile.field.label.FLEET_VOLUME_ESTIMATED,
							margin: '3 0 0 0',
							layout: 'hbox',
							scrollable: {
								x: false,
								scrollbars: false
							},
							defaults: {
								width: 86,
								margin: '0 0 0 2',
								fieldStyle: 'text-align:center;'
							}
						},
						{
							xtype: 'bcTextArea',
							width: 650,
							height: 50,
							padding: '10 0 0 0',
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							fieldLabel: PSAFS.i18n.text.customer.profile.fleetPoolProfile.textArea.label.CONVERTERS,
							metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.converters,
							bind: {
								value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.converters.name + '}'
							}
						}
					]
				},
				{
					xtype: 'container',
					layout: {
						type: 'vbox',
						pack: 'center',
						align: 'middle'
					},
					items: [
						{
							xtype: 'bcFormPanel',
							margin: '0 0 0 30',
							width: 460,
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							defaults: {
								xtype: 'container',
								layout: {
									type: 'hbox',
									align: 'stretch'
								},
								defaults: {
									labelWidth: 180,
									width: 120
								}
							},
							bind: {
								fieldDescriptorList: '{customerCarPoolProfileFieldDescriptorList}'
							},
							items: [
								{
									padding: '0 0 0 180',
									items: [
										{
											xtype: 'box',
											cls: 'fleetPoolProfileRowLabel',
											html: PSAFS.i18n.text.customer.profile.fleetPoolProfile.row.label.OUTRIGHT_PURCHASE
										},
										{
											xtype: 'box',
											cls: 'fleetPoolProfileRowLabel',
											html: PSAFS.i18n.text.customer.profile.fleetPoolProfile.row.label.LEASER
										}
									]
								},
								{
									items: [
										{
											xtype: 'bcNumberField',
											minValue: 0,
											width: 300,
											fieldLabel: PSAFS.i18n.text.customer.profile.field.label.POTENTIAL_VOLUME,
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.totalAnnualDemand,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.totalAnnualDemand.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										},
										{
											xtype: 'bcNumberField',
											minValue: 0,
											padding: '0 0 0 10',
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserTotalAnnualDemand,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserTotalAnnualDemand.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										}
									]
								},

								{
									items: [
										{
											xtype: 'bcNumberField',
											minValue: 0,
											width: 300,
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.peugeotAnnualDemand,
											fieldLabel: PSAFS.i18n.text.customer.profile.field.label.PEUGEOTANNUALDEMAND,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.peugeotAnnualDemand.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										},
										{
											xtype: 'bcNumberField',
											minValue: 0,
											padding: '0 0 0 10',
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserPeugeotAnnualDemand,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserPeugeotAnnualDemand.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										}
									]
								},
								{
									items: [
										{
											xtype: 'bcNumberField',
											minValue: 0,
											width: 300,
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.citroenAnnualDemand,
											fieldLabel: PSAFS.i18n.text.customer.profile.field.label.CITROENANNUALDEMAND,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.citroenAnnualDemand.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										}, {
											xtype: 'bcNumberField',
											minValue: 0,
											padding: '0 0 0 10',
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserCitroenAnnualDemand,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserCitroenAnnualDemand.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										}
									]

								},
								{
									items: [
										{
											xtype: 'bcNumberField',
											minValue: 0,
											width: 300,
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.dsAnnualDemand,
											fieldLabel: PSAFS.i18n.text.customer.profile.field.label.DSANNUALDEMAND,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.dsAnnualDemand.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										},
										{
											xtype: 'bcNumberField',
											minValue: 0,
											padding: '0 0 0 10',
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserDsAnnualDemand,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserDsAnnualDemand.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										}
									]
								},
								{
									items: [
										{
											xtype: 'bcNumberField',
											minValue: 0,
											width: 300,
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.opelAnnualDemand,
											fieldLabel: PSAFS.i18n.text.customer.profile.field.label.OPELANNUALDEMAND,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.opelAnnualDemand.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										},
										{
											xtype: 'bcNumberField',
											minValue: 0,
											padding: '0 0 0 10',
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserOpelAnnualDemand,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserOpelAnnualDemand.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										}
									]
								},
								{
									items: [
										{
											xtype: 'bcNumberField',
											minValue: 0,
											width: 300,
											fieldLabel: PSAFS.i18n.text.customer.profile.field.label.DURATION + " ("
												+ PSAFS.i18n.text.common.field.label.PC + ")",
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.passengerCarLifetime,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.passengerCarLifetime.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										},
										{
											xtype: 'bcNumberField',
											minValue: 0,
											padding: '0 0 0 10',
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserPassengerCarLifetime,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserPassengerCarLifetime.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										}
									]
								},
								{
									items: [
										{
											xtype: 'bcNumberField',
											minValue: 0,
											width: 300,
											fieldLabel: PSAFS.i18n.text.customer.profile.field.label.YEARLY_MILEAGE + " ("
												+ PSAFS.i18n.text.common.field.label.PC + ")",
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.annualPassengerCarMileage,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.annualPassengerCarMileage.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										}, {
											xtype: 'bcNumberField',
											minValue: 0,
											padding: '0 0 0 10',
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserAnnualPassengerCarMileage,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserAnnualPassengerCarMileage.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										}
									]

								},
								{
									items: [
										{
											xtype: 'bcNumberField',
											minValue: 0,
											width: 300,
											fieldLabel: PSAFS.i18n.text.customer.profile.field.label.DURATION + " ("
												+ PSAFS.i18n.text.common.field.label.LCV + ")",
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.commercialCarLifetime,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.commercialCarLifetime.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										},
										{
											xtype: 'bcNumberField',
											minValue: 0,
											padding: '0 0 0 10',
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserCommercialCarLifetime,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserCommercialCarLifetime.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										}
									]
								},
								{
									items: [
										{
											xtype: 'bcNumberField',
											minValue: 0,
											width: 300,
											fieldLabel: PSAFS.i18n.text.customer.profile.field.label.YEARLY_MILEAGE + " ("
												+ PSAFS.i18n.text.common.field.label.LCV + ")",
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.annualCommercialCarMileage,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.annualCommercialCarMileage.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										}, {
											xtype: 'bcNumberField',
											minValue: 0,
											padding: '0 0 0 10',
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserAnnualCommercialCarMileage,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserAnnualCommercialCarMileage.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										}
									]
								},
								{
									items: [
										{
											xtype: 'bcNumberField',
											minValue: 0,
											width: 300,
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.electricThermicShare,
											fieldLabel: PSAFS.i18n.text.customer.profile.field.label.ELECTRICT_THERMIC_SHERE,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.electricThermicShare.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										},
										{
											xtype: 'bcNumberField',
											minValue: 0,
											padding: '0 0 0 10',
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserElectricThermicShare,
											bind: {
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.leaserElectricThermicShare.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										}
									]
								},
								{
									items: [
										{
											xtype: 'bcKeyValueCombo',
											fieldLabel: PSAFS.i18n.text.customer.profile.field.label.ACQUISITION_TYPE,
											metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.financingType,
											editable: true,
											forceSelection: true,
											matchFieldWidth: false,
											flex: 1,
											//labelWidth: 180,
											padding: '0 10 0 0',
											bind: {
												store: '{customerFinancingTypeStore}',
												selection: '{selectedFinancingType}',
												value: '{customerCarPoolProfileData.' + PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.financingType.name + '}',
												disabled: '{customerCarPoolProfileDisabled}'
											}
										}

									]
								}
							]
						},
						{
							xtype: 'bcGridPanel',
							reference: 'carPoolProfileLeaserGrid',
							sortable: false,
							sortableColumns: false,
							enableColumnMove: false,
							enableColumnResize: false,
							bind: {
								store: '{carPoolProfileLeaserStore}',
								selection: '{carPoolProfileLeaserSelection}',
								modeBehavior: '{carPoolProfileLeaserMB}'
							},
							tbar: [
								PSAFS.component.Button.createButtonNew({
									handler: 'onLeaserGridAdd',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
								}),
								PSAFS.component.Button.createButtonDelete({
									handler: 'onLeaserGridRemove',
									behavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
									modeBehavior: null,
									bind: {
										behavior: '{leaserGridRemoveBtnBehaviour}'
									}
								})
							],
							bbar: [
								'->',
								{
									xtype: 'bcDisplayField',
									fieldStyle: 'text-align: right; text-transform: none;',
									margin: '0 94 0 0',
									width: 150,
									// renderer: function(value){
									// 	return 	PSAFS.i18n.text.customer.profile.carPoolProfileLeaserGrid.tbar.label.TOTAL_CAR_COUNT + ':  ' + value;
									// },
									bind: {
										value: '{carPoolProfileLeaserGridTotalCarCount}'
									}
								}
							],
							viewConfig: {
								markDirty: false
							},
							listeners: {
								itemdblclick: 'onCarPoolProfileLeaserGridClick',
							},
							maxHeight: 800,
							width: 450,
							padding: '5 0 0 0',
							columns: function () {
								const mItem = PSAFS.modelGen.customer.CustomerCarPoolProfileLeaserItemOTOModel.metadata,
									getCol = BC.utils.ClassicGridUtils.getColumnByType;
								return [
									getCol({
										text: PSAFS.i18n.text.customer.profile.carPoolProfileLeaserGrid.column.label.LEASERLEGALNAME,
										metadata: mItem.leaser,
										//width: 110,
										flex: 1,
										cellTooltip: true,
										renderer: 'carPoolProfileGridRenderer'
									}),
									getCol({
										text: PSAFS.i18n.text.customer.profile.carPoolProfileLeaserGrid.column.label.LEASERPERSONNAME,
										metadata: mItem.leaserPerson,
										cellTooltip: true,
										flex: 1,
										renderer: 'carPoolProfileGridRenderer'
									}),
									getCol({
										text: PSAFS.i18n.text.customer.profile.carPoolProfileLeaserGrid.column.label.CARCOUNT,
										metadata: mItem.carCount,
										cellTooltip: true,
										width: 90,

									}),
									getCol({
										xtype: 'gridcolumn',
										text: PSAFS.i18n.text.customer.profile.carPoolProfileLeaserGrid.column.label.CARSHARE,
										metadata: mItem.carShare,
										cellTooltip: true,
										renderer: function (value) {
											return Ext.util.Format.percent(value);
										},
										width: 90,
									})
								]
							}
						}
					]
				}
			]
		},
		{
			xtype: 'bcFormPanel',
			bodyPadding: 0,
			bind: {
				fieldDescriptorList: '{customerCarPoolProfileFieldDescriptorList}'
			},
			listeners: {
				'afterlayout': 'repositionRadioGroup'
			},
			items: [
				{
					xtype: 'bcPrimitiveValueCombobox',
					metadata: PSAFS.modelGen.customer.CustomerCarPoolProfileOTOModel.metadata.year,
					queryMode: 'local',
					forceSelection: true,
					width: 80,
					modeBehavior: BC.utils.BehaviorUtils.createModeBehavior(BC.utils.BehaviorUtils.behaviors.ENABLED, BC.utils.BehaviorUtils.behaviors.DISABLED, BC.utils.BehaviorUtils.HIDDEN),
					bind: {
						store: '{yearComboStore}',
						selection: '{yearComboSelect}'
					},
					listeners: {
						select: 'onYearSelect'
					}
				}
			]
		}
	],

	/**
	 * @override {@link Ext.form.Panel#isValid()}
	 * @return {boolean}
	 */
	isValid: function () {
		return this.callParent([arguments]) && this.lookupController().isVehicleSegmentValid();
	}
});
