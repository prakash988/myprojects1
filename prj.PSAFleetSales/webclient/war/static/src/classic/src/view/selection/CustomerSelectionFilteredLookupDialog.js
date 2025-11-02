/**
 * CustomerSelectionFilteredLookupDialog
 *
 * @author Sreeraj Rajappan
 * @since 21-02-2018
 */
Ext.define('PSAFS.view.selection.CustomerSelectionFilteredLookupDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerSelectionFilteredLookupDialog',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.BooleanCombo',
		'BC.component.form.CheckBox',
		'BC.component.form.ComboBox',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.GridPanel',
		'BC.component.grid.column.RowNumbererColumn',
		'BC.component.multiselector.MultiSelector',
		'BC.i18n',
		'BC.model.PrimitiveValueModel',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.Label',
		'Ext.layout.container.HBox',
		'Ext.layout.container.Table',
		'Ext.layout.container.VBox',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerPersonDetailOTOModel',
		'PSAFS.modelGen.customer.selection.CustomerSelectionFilterITOModel',
		'PSAFS.modelGen.dealer.DealerItemOTOModel',
		'PSAFS.modelGen.system.UserKeyValueOTOModel',
		'PSAFS.view.selection.CustomerSelectionFilteredLookupDialogController',
		'PSAFS.view.selection.CustomerSelectionFilteredLookupDialogViewModel'
	],

	uses: [
		'PSAFS.view.common.ZipSelectorDialog',
		'PSAFS.view.common.dealer.DealerSelectionDialog'
	],

	viewModel: { type: 'psafsCustomerSelectionFilteredLookupDialogViewModel' },
	controller: 'psafsCustomerSelectionFilteredLookupDialogController',

	lazyItems: [
		{
			xtype: 'psafsZipSelectorDialog',
			lazyConfigName: 'zipSelectorDialog'
		},
		{
			xtype: 'psafsDealerSelectionDialog',
			lazyConfigName: 'dealerSelectionDialog'
		},
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'responsiblePersonDialog',
			width: 420,
			height: 150,
			modal: true,
			validateOnShow: true,
			modeHolder: true,
			resetOnShow: false,

			form: {
				markEditableFields: true,
				buttons: [
					PSAFS.component.Button.createButtonOk({
						handler: 'onResponsibleUserDialogOk',
						disabled: true,
						formBind: true
					}),
					PSAFS.component.Button.createButtonCancel({
						handler: 'onResponsibleUserDialogCancel'
					})
				],
				items: [
					{
						xtype: 'bcComboBox',
						fieldLabel: PSAFS.i18n.text.customer.person.field.label.RESPONSIBLE_PERSON,
						emptyText: PSAFS.i18n.text.customer.person.finding.text.EMPTYTEXT,
						editable: true,
						forceSelection: true,
						hideTrigger: true,
						minChars: 3,
						width: 390,
						labelWidth: 120,
						allowBlank: false,
						queryParam: 'query',
						name: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.responsiblePersonList.name,
						bind: {
							store: '{responsiblePersonStore}'
						},
						listeners: {
							select: 'onResponsiblePersonSelect'
						}
					}
				]
			}
		}
	],

	width: 1100,
	height: 550,
	modal: true,
	validateOnShow: true,
	modeHolder: true,
	bind: {
		mode: '{filterDialogMode}'
	},
	listeners: {
		show: 'onDialogShow'
	},
	layout: 'fit',

	form: {
		xtype: 'bcFormPanel',
		scrollable: true,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonSave({
				handler: 'onSaveDialog',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					text: '{saveBtnText}',
					modeBehavior: '{saveBtnModeBehavior}'
				}
			}),
			PSAFS.component.Button.createButtonCancel({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
				handler: 'onCloseDialog'
			})
		],
		items: [
			{
				xtype: 'container',
				layout: {
					type: 'hbox'
				},
				items: [
					{
						xtype: 'bcKeyValueCombo',
						fieldLabel: PSAFS.i18n.text.customer.selection.field.label.SELECTIONTYPE,
						metadata: PSAFS.modelGen.customer.selection.CustomerSelectionFilterITOModel.metadata.customerSelectionType,
						width: 560,
						editable: false,
						bind: {
							store: '{customerSelectionTypesStore}',
							selection: '{selectedSelectionType}'
						},
						allowBlank: false,
						listeners:{
							select: 'onSelectSelectionType'
						}
					},
					{
						xtype: 'container',
						flex: 1,
						layout: {
							type: 'vbox',
							align: 'right',
							pack: 'end'
						},
						items: [
							{
								xtype: 'box',
								height: 50,
								bind: {
									html: '<p style="text-align: right; margin: 0;">'+ '{filterResult}' + '</p>'
								}
							},
							{
								xtype: 'button',
								text: PSAFS.i18n.text.customer.selection.btn.label.TESTFILTER,
								highlight: true,
								maxWidth: 140,
								iconCls: 'icon-applyfilter',
								handler: 'onTestFilterClick',
								disabled: true,
								bind: {
									disabled: '{!selectedSelectionType}'
								}
							}
						]
					}
				]
			},
			{
				xtype: 'box',
				margin: '15 0',
				autoEl: {
					tag: 'hr'
				}
			},
			{
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'bcCheckBox',
						boxLabel: PSAFS.i18n.text.customer.selection.field.label.BYDEALER,
						disabled: true,
						bind: {
							disabled: '{!selectedSelectionType}',
							value: '{byDealer}'
						},
						listeners: {
							change: 'onDealerCheckChange'
						}
					},
					{
						xtype: 'bcGridPanel',
						disabled: true,
						bind: {
							store: '{dealerGridStore}',
							selection: '{selectedDealer}',
							disabled: '{!byDealer}'
						},
						cls: 'bordered-component',
						height: 171,
						width: 700,
						margin: '5 0 0 20',

						tbar: [
							PSAFS.component.Button.createButtonNew({
								text: '',
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
								disabled: true,
								bind: {
									disabled: '{!byDealer}'
								},
								handler: 'onCreateDealerItem'
							}),
							PSAFS.component.Button.createButtonDelete({
								text: '',
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
								disabled: true,
								bind: {
									disabled: '{!byDealer}'
								},
								handler: 'onDeleteDealerItem'
							})
						],
						columns: function () {
							var getCol = BC.utils.ClassicGridUtils.getColumnByType,
								metaData = PSAFS.modelGen.dealer.DealerItemOTOModel.metadata;

							return [
								{
									xtype: 'bcRowNumbererColumn'
								},
								getCol({
									text: PSAFS.i18n.text.dealer.field.label.ACTIVE,
									tooltip: PSAFS.i18n.text.dealer.field.label.ACTIVE,
									iconMapper: PSAFS.IconClassMap,
									metadata: metaData.isActive,
									cellTooltip: true,
									iconOnly: true
								}),
								getCol({
									text: PSAFS.i18n.text.dealer.field.label.USERCARDEALERTYPENAME,
									tooltip: PSAFS.i18n.text.dealer.field.label.USERCARDEALERTYPENAME,
									metadata: metaData.usedCarDealerTypeName,
									hidden: true,
									cellTooltip: true,
									bind: {
										hidden: '{!isPeugeotContext}'
									}
								}),
								getCol({
									text: PSAFS.i18n.text.dealer.grid.field.label.DEALERNUMBER,
									tooltip: PSAFS.i18n.text.dealer.grid.field.label.DEALERNUMBER,
									metadata: metaData.dealerNumber,
									cellTooltip: true
								}),
								getCol({
									text: PSAFS.i18n.text.common.field.label.ZIP,
									tooltip: PSAFS.i18n.text.common.field.label.ZIP,
									metadata: metaData.zip,
									cellTooltip: true
								}),
								getCol({
									text: PSAFS.i18n.text.common.field.label.CITY,
									tooltip: PSAFS.i18n.text.common.field.label.CITY,
									metadata: metaData.city,
									cellTooltip: true
								}),
								getCol({
									text: PSAFS.i18n.text.common.field.label.KAMSALESAREA,
									tooltip: PSAFS.i18n.text.common.field.label.KAMSALESAREA,
									metadata: metaData.kamSalesAreaName,
									cellTooltip: true
								}),
								getCol({
									text: PSAFS.i18n.text.common.field.label.DEALERSALESAREA,
									tooltip: PSAFS.i18n.text.common.field.label.DEALERSALESAREA,
									metadata: metaData.salesAreaName,
									cellTooltip: true
								}),
								getCol({
									text: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
									tooltip: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
									metadata: metaData.responsibleSalesAreaKamUserName,
									cellTooltip: true
								}),
								getCol({
									text: PSAFS.i18n.text.common.field.label.B2B_USER,
									tooltip: PSAFS.i18n.text.common.field.label.B2B_USER,
									metadata: metaData.responsibleSalesAreaB2bUserName,
									cellTooltip: true
								})
							];
						}
					}
				]
			},
			{
				xtype: 'container',
				layout: {
					type: 'table',
					columns: 3
				},
				defaults: {
					xtype: 'container',
					height: 200,
					layout: {
						type: 'vbox',
						align: 'top'
					}
				},
				margin: '10 0 0 0',
				items: [
					{
						items: [
							{
								xtype: 'bcCheckBox',
								boxLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERTYPE,
								disabled: true,
								bind: {
									disabled: '{!selectedSelectionType}',
									value: '{isCustomerTypeChecked}'
								},
								listeners: {
									change: 'onCustomerCheckChange'
								}
							},
							{
								xtype: 'container',
								width: 300,
								height: 160,
								margin: '5 0 0 20',
								layout: 'fit',
								items: [
									{
										xtype: 'bcMultiSelector',
										title: BC.i18n.text.common.btn.choose.LABEL,
										fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
										header: false,
										componentCls: 'borderedMultiSelectorGrid',
										reference: 'addressTypeMultiSelector',
										tbar: [
											PSAFS.component.Button.createButtonChoose({
												handler: 'onAddressTypeBtnClick',
												bind: {
													disabled: '{!isCustomerTypeChecked}'
												}
											})
										],
										search: {
											field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
											bind: {
												store: '{addressTypeStore}'
											}
										},
										bind: {
											store: '{selectedAddressTypeStore}'
										}
									}
								]
							}
						]
					},
					{
						margin: '0 0 0 10',
						items: [
							{
								xtype: 'bcCheckBox',
								disabled: true,
								boxLabel: PSAFS.i18n.text.customer.interest.field.label.INTEREST,
								bind: {
									disabled: '{!selectedSelectionType}',
									value: '{isInterestTypeChecked}'
								},
								listeners: {
									change: 'onInterestCheckChange'
								}
							},
							{
								xtype: 'container',
								width: 300,
								height: 160,
								layout: 'fit',
								margin: '5 0 0 20',
								items: [
									{
										xtype: 'bcMultiSelector',
										fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
										header: false,
										componentCls: 'borderedMultiSelectorGrid',
										reference: 'interestTypeMultiSelector',
										tbar: [
											PSAFS.component.Button.createButtonChoose({
												handler: 'onInterestTypeBtnClick',
												bind: {
													disabled: '{!isInterestTypeChecked}'
												}
											})
										],
										search: {
											field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
											bind: {
												store: '{interestTypeStore}'
											}
										},
										bind: {
											store: '{selectedInterestTypeStore}'
										}
									}
								]
							}
						]
					},
					{
						margin: '0 0 0 10',
						items: [
							{
								xtype: 'bcCheckBox',
								disabled: true,
								boxLabel: PSAFS.i18n.text.customer.profile.field.label.BRANCH,
								bind: {
									disabled: '{!selectedSelectionType}',
									value: '{isBranchChecked}'
								},
								listeners: {
									change: 'onBranchCheckChange'
								}
							},
							{
								xtype: 'container',
								width: 300,
								height: 160,
								layout: 'fit',
								margin: '5 0 0 20',
								items: [
									{
										xtype: 'bcMultiSelector',
										fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
										header: false,
										componentCls: 'borderedMultiSelectorGrid',
										reference: 'branchesMultiSelector',

										tbar: [
											PSAFS.component.Button.createButtonChoose({
												handler: 'onBranchBtnClick',
												bind: {
													disabled: '{!isBranchChecked}'
												}
											})
										],
										search: {
											field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
											bind: {
												store: '{customerBranchesStore}'
											}
										},
										bind: {
											store: '{selectedBranchesStore}'
										}
									}
								]
							}
						]
					}

				]
			},
			{
				xtype: 'container',
				layout: {
					type: 'table',
					columns: 3
				},
				defaults: {
					xtype: 'container',
					height: 200,
					layout: {
						type: 'vbox',
						align: 'top'
					}
				},
				items: [
					{
						items: [
							{
								xtype: 'bcCheckBox',
								boxLabel: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
								disabled: true,
								bind: {
									disabled: '{!selectedSelectionType}',
									value: '{isKamChecked}'
								},
								listeners: {
									change: 'onKAMCheckChange'
								}
							},
							{
								xtype: 'container',
								width: 300,
								height: 160,
								margin: '5 0 0 20',
								layout: 'fit',
								items: [
									{
										xtype: 'bcMultiSelector',
										title: BC.i18n.text.common.btn.choose.LABEL,
										fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
										header: false,
										reference: 'kamMultiSelector',
										componentCls: 'borderedMultiSelectorGrid',
										tbar: [
											PSAFS.component.Button.createButtonChoose({
												handler: 'onKamBtnClick',
												bind: {
													disabled: '{!isKamChecked}'
												}
											})
										],
										search: {
											field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
											bind: {
												store: '{kamStore}'
											}
										},
										bind: {
											store: '{selectedKamStore}'
										}
									}
								]
							}
						]
					},
					{
						margin: '0 0 0 10',
						items: [
							{
								xtype: 'bcCheckBox',
								boxLabel: PSAFS.i18n.text.customer.title.CONTACTCONSENT,
								disabled: true,
								bind: {
									disabled: '{!selectedSelectionType}',
									value: '{isConsentChecked}'
								},
								listeners: {
									change: 'onConsentCheckChange'
								}
							},
							{
								xtype: 'container',
								width: 300,
								height: 130,
								margin: '35 0 0 20',
								padding: '10',
								cls: 'bordered-component',
								layout: 'fit',
								defaults: {
									xtype: 'container',
									maxHeight: 25,
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
									defaults: {
										xtype: 'bcBooleanCombo',
										addEmptyValue: true,
										disabled: true,
										width: 50,
										iconMapper: PSAFS.IconClassMap,
										bind: {
											disabled: '{!isConsentChecked}'
										}
									}
								},
								items: [
									{
										items: [
											{
												reference: 'isPhoneNotAllowedCombo',
												metadata: PSAFS.modelGen.customer.selection.CustomerSelectionFilterITOModel.metadata.isPhoneNotAllowed,
												bind: {
													value: '{isPhoneNotAllowed}'
												},
												listeners: {
													select: 'onConsentSelect'
												}
											},
											{
												xtype: 'label',
												text: PSAFS.i18n.text.customer.consent.field.label.BYPHONE,
												flex: 1,
												margin: '3 0 0 10'
											}
										]
									},
									{
										items: [
											{
												reference: 'isMobileNotAllowedCombo',
												metadata: PSAFS.modelGen.customer.selection.CustomerSelectionFilterITOModel.metadata.isMobileNotAllowed,
												bind: {
													value: '{isMobileNotAllowed}'
												},
												listeners: {
													select: 'onConsentSelect'
												}
											},
											{
												xtype: 'label',
												text: PSAFS.i18n.text.customer.consent.field.label.BYHANDY,
												flex: 1,
												margin: '3 0 0 10'
											}
										]
									},
									{
										items: [
											{
												reference: 'isEmailNotAllowedCombo',
												metadata: PSAFS.modelGen.customer.selection.CustomerSelectionFilterITOModel.metadata.isEmailNotAllowed,
												bind: {
													value: '{isEmailNotAllowed}'
												},
												listeners: {
													select: 'onConsentSelect'
												}
											},
											{
												xtype: 'label',
												text: PSAFS.i18n.text.customer.consent.field.label.BYEMAIL,
												flex: 1,
												margin: '3 0 0 10'
											}
										]
									},
									{
										items: [
											{
												reference: 'isPostNotAllowedCombo',
												metadata: PSAFS.modelGen.customer.selection.CustomerSelectionFilterITOModel.metadata.isPostNotAllowed,
												bind: {
													value: '{isPostNotAllowed}'
												},
												listeners: {
													select: 'onConsentSelect'
												}
											},
											{
												xtype: 'label',
												text: PSAFS.i18n.text.customer.consent.field.label.BYPOST,
												flex: 1,
												margin: '3 0 0 10'
											}
										]
									}
								]
							}
						]
					},
					{
						margin: '0 0 0 10',
						items: [
							{
								xtype: 'bcCheckBox',
								boxLabel: PSAFS.i18n.text.common.field.label.ZIP,
								disabled: true,
								bind: {
									disabled: '{!selectedSelectionType}',
									value: '{isZipChecked}'
								},
								listeners: {
									change: 'onZipCheckChange'
								}
							},
							{
								xtype: 'container',
								width: 300,
								height: 160,
								layout: 'fit',
								margin: '5 0 0 20',
								items: [
									{
										xtype: 'bcGridPanel',
										hideHeaders: true,
										scrollable: true,
										componentCls: 'borderedMultiSelectorGrid',
										height: 140,
										disabled: true,
										bind: {
											store: '{zipStore}',
											selection: '{selectedZip}',
											disabled: '{!isZipChecked}'
										},

										tbar: [
											PSAFS.component.Button.createButtonChoose({
												handler: 'onZipSelectClick',
												disabled: true,
												hidden: false,
												bind: {
													disabled: '{!isZipChecked}'
												}
											}),
											PSAFS.component.Button.createButtonDelete({
												handler: 'onRemoveZip',
												text: BC.i18n.text.common.btn.remove.LABEL,
												disabled: true,
												modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
												bind: {
													disabled: '{!isZipChecked}'
												}
											})
										],
										columns: function () {
											var getCol = BC.utils.ClassicGridUtils.getColumnByType,
												metaData = BC.model.PrimitiveValueModel.metadata;

											return [
												{
													xtype: 'bcRowNumbererColumn'
												},
												getCol({
													metadata: metaData.text,
													flex: 1,
													cellTooltip: true
												})
											];
										}
									}
								]
							}
						]
					}
				]
			},
			{
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'bcCheckBox',
						boxLabel: PSAFS.i18n.text.customer.selection.field.BYRESPONSIBLEPERSON,
						disabled: true,
						bind: {
							disabled: '{!responsiblePersonDisabled}',
							value: '{byResponsiblePerson}'
						},
						listeners: {
							change: 'onResponsiblePersonCheckChange'
						}
					},
					{
						xtype: 'bcGridPanel',
						disabled: true,
						bind: {
							store: '{responsiblePersonGridStore}',
							selection: '{selectedCustomerPerson}',
							disabled: '{!responsiblePersonDisabled}'
						},
						cls: 'bordered-component',
						height: 171,
						width: 700,
						margin: '5 0 0 20',
						tbar: [
							PSAFS.component.Button.createButtonNew({
								text: '',
								disabled: true,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
								bind: {
									disabled: '{!byResponsiblePerson}'
								},
								handler: 'onCreateCustomerItem'
							}),
							PSAFS.component.Button.createButtonDelete({
								text: '',
								disabled: true,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
								bind: {
									disabled: '{!byResponsiblePerson}'
								},
								handler: 'onDeleteCustomerItem'
							})
						],

						columns: function () {
							var getCol = BC.utils.ClassicGridUtils.getColumnByType,
								metaData = PSAFS.modelGen.system.UserKeyValueOTOModel.metadata;

							return [
								{
									xtype: 'bcRowNumbererColumn'
								},
								getCol({
									text: PSAFS.i18n.text.common.field.label.FIRSTNAME,
									tooltip: PSAFS.i18n.text.dealer.field.label.ACTIVE,
									metadata: metaData.firstName,
									iconMapper: PSAFS.IconClassMap,
									cellTooltip: true,
									iconOnly: true
								}),
								getCol({
									text: PSAFS.i18n.text.common.field.label.LASTNAME,
									tooltip: PSAFS.i18n.text.common.field.label.LASTNAME,
									metadata: metaData.lastName,
									cellTooltip: true
								}),
								getCol({
									text: PSAFS.i18n.text.customer.person.field.label.USER_ROLE,
									tooltip: PSAFS.i18n.text.customer.person.field.label.USER_ROLE,
									metadata: metaData.userRole,
									cellTooltip: true
								})
							];
						}
					}
				]
			}
		]
	}
});