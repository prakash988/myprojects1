/**
 * Financial Approval Base Data Sub Tab
 *
 * @author bretislav.kindl
 * @since 21.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsFinancialApprovalBaseDataSubTab',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.BooleanCombo',
		'BC.component.form.CheckBox',
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.FileUploadField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.NumberField',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.component.grid.GridPanel',
		'BC.component.multiselector.MultiSelectorField',
		'BC.component.multiselector.MultiSelectorTreeSearch',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.layout.container.Column',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'Ext.util.Format',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.base.AvailableFinancialApprovalCarSegmentOTOModel',
		'PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel',
		'PSAFS.modelGen.finance.approval.base.FinancialApprovalDocumentOTOModel',
		'PSAFS.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTabController',
		'PSAFS.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTabViewModel'
	],

	controller: 'psafsFinancialApprovalBaseDataSubTabController',
	viewModel: { type: 'psafsFinancialApprovalBaseDataSubTabViewModel' },

	listeners: {
		render: 'onRender'
	},

	lazyItems: [{
		xtype: 'bcFormDialogWindow',
		lazyConfigName: 'addDocumentDialog',
		width: 500,
		title: PSAFS.i18n.text.view.finance.approval.detail.authorization.addDocumentDialog.TITLE,

		closable: false,
		constrain: true,
		modal: true,
		autoForceMode: true,
		validateOnShow: true,
		resetOnShow: true,

		form: {
			xtype: 'bcFormPanel',
			margin: 0,
			padding: 0,
			width: 350,
			markEditableFields: true,
			trackResetOnLoad: true,
			bindToRecord: 'financialApprovalNewDocumentRecord',
			bbar: ['->', PSAFS.component.Button.createButtonOk({
				handler: 'onAddNewDocumentAttachment',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			}), PSAFS.component.Button.createButtonClose({
				handler: 'onCloseDialog', modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			})],

			layout: {
				type: 'vbox', align: 'stretch'
			},
			items: [{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.addDocumentDialog.FINANCIALAPPROVALDOCUMENTTYPEID,
				name: 'financialApprovalDocumentType',
				allowBlank: false,
				forceSelection: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
				defaultBindProperty: 'selection',
				bind: {
					store: '{financialApprovalDocumentTypeStore}'
				}
			}, {
				xtype: 'bcFileUploadField',
				downloadAllowed: true,
				name: 'documentId',
				allowBlank: false,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
				fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.addDocumentDialog.DOCUMENTID,
			}]
		}
	}],

	title: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.TITLE,

	layout: {
		//type: 'hbox', align: 'stretch'
		type: 'fit'
	},

	modeHolder: true,
	bind: {
		mode: '{tabMode}'
	},

	items: [{
		xtype: 'bcFormPanel',
		bindToRecord: 'financialApprovalBaseDataSubTabRecord',
		markEditableFields: true,
		scrollable: true,
		flex: 1,
		fieldDefaults: {
			labelWidth: 230,
			//width: 500
		},
		layout: {
			type: 'column'
		},
		bind: {
			fieldDescriptorList: '{financialApprovalBaseDataSubTabRecord.fieldDescriptorList}'
		},
		tbar: [
			PSAFS.component.Button.createButtonSave({
				handler: 'onSave', hidden: true, formBind: true, bind: {
					permissionLevel: '{financialApprovalBaseDataSubTabRecord.' + PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.financialApprovalBaseDataModificationPermissionLevel.name + '}'
				}
			}),
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit', hidden: true, bind: {
					permissionLevel: '{financialApprovalBaseDataSubTabRecord.' + PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.financialApprovalBaseDataModificationPermissionLevel.name + '}'
				}
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancelEdit',
			}),
			{
				xtype: 'tbseparator',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForCreateOnly
			},
			PSAFS.component.Button.createButton({
				text: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.button.LOAD_PREVIOUS_DATA,
				handler: 'onLoadPreviousData',
				iconCls: 'fas fa-database',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForCreateOnly
			}),
		],
		items: [
			{
				xtype: 'container',
				margin: '0 20 0 0',
				layout: {
					type: 'vbox'
				},
				items: [
					{
						xtype: 'fieldset',
						title: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.keyDataFieldset.TITLE,
						layout: {
							type: 'hbox'
						},
						margin: '0 20 0 0',
						minHeight: 424,
						items: [
							{
								xtype: 'container',
								width: 720,
								layout: {
									type: 'vbox'
								},
								defaults: {
									width: 640,
								},
								items: [
									{
										xtype: 'bcKeyValueCombo',
										fieldLabel: PSAFS.i18n.text.MARKET,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.market,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.marketFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										defaultBindProperty: 'selection',
									},
									{
										xtype: 'bcKeyValueCombo',
										fieldLabel: PSAFS.i18n.text.BRAND,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.mandant,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.mandantFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										defaultBindProperty: 'selection',
										forceSelection: true,
										bind: {
											store: '{mandantStore}'
										},
										listeners: {
											select: 'onValidationTriggerFieldChange'
										}
									},
									{
										xtype: 'bcKeyValueCombo',
										reference: 'responsibleUserCombo',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.RESPONSIBLEUSER,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.responsibleUser,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										defaultBindProperty: 'selection',
										bind: {
											store: '{responsibleUserStore}'
										},
										editable: true,
										forceSelection: true,
										hideTrigger: false,
										minChars: 3,
										queryCaching: false,
										queryParam: 'query',
									},
									{
										xtype: 'bcTextField',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.PROFITABILITYSTUDYCODE,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.profitabilityStudyCode,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.profitabilityStudyCodeFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									},
									{
										xtype: 'bcCheckBox',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTab.confidential.LABEL,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.confidential,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.isConfidentialFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										width: 30,
										listeners: {
											change: 'onConfidentialChange'
										}
									},
									{
										xtype: 'bcNumberField',
										minValue: 0,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.TOTALCARCOUNT,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.totalCarCount,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.totalCarCountFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										format: BC.utils.NumberUtils.formats.INTEGER,
										listeners: {
											change: 'onValidationTriggerFieldChange'
										}
									},
									{
										xtype: 'bcNumberField',
										minValue: 0,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.field.REQUESTEDTOTALCARCOUNT,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.requestedTotalCarCount,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.requestedTotalCarCountFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										format: BC.utils.NumberUtils.formats.INTEGER,
									},
									{
										xtype: 'bcNumberField',
										minValue: 0,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.ICECARCOUNT,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.iceCarCount,
										//permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.iceCarCountFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
										format: BC.utils.NumberUtils.formats.INTEGER,
										// listeners: {
										// 	change: 'onValidationTriggerFieldChange'
										// }
									},
									{
										xtype: 'container', layout: {
											type: 'hbox'
										},
										items: [
											{
												xtype: 'bcNumberField',
												minValue: 0,
												maxValue: 100,
												fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.BEVPERCENTAGE,
												metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.bevPercentage,
												permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.bevPercentageFieldPermissionLevel,
												modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
												format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT,
												listeners: {
													change: 'onValidationTriggerFieldChange'
												}
											},
											{
												xtype: 'bcNumberField',
												fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.BEVCARCOUNT,
												metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.bevCarCount,
												modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
												format: BC.utils.NumberUtils.formats.INTEGER,
												minValue: 0,
												labelWidth: 140,
												width: 224,
												margin: '0 10'
											}
										]
									},
									{
										xtype: 'container',
										layout: {
											type: 'hbox'
										},
										items: [
											{
												xtype: 'bcNumberField',
												minValue: 0,
												maxValue: 100,
												fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.PHEVPERCENTAGE,
												metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.phevPercentage,
												permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.phevPercentageFieldPermissionLevel,
												modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
												format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT,
												listeners: {
													change: 'onValidationTriggerFieldChange'
												}
											},
											{
												xtype: 'bcNumberField',
												fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.PHEVCARCOUNT,
												metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.phevCarCount,
												modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
												format: BC.utils.NumberUtils.formats.INTEGER,
												minValue: 0,
												labelWidth: 140,
												width: 224,
												margin: '0 10'
											}
										]
									},
									{
										xtype: 'bcNumberField',
										//minValue: 0,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.GROSSPROFITPERCAR,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.grossProfitPerCar,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.grossProfitPerCarFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										format: function (value) {
											const currencySymbol = this.lookupViewModel().get('financialApprovalBaseDataSubTabRecord.' + PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.currencySymbol.name);

											return (value)
												? Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + currencySymbol)
												: null;
										},
										width: 405,
									},
									{
										xtype: 'bcNumberField',
										// minValue: 0,
										// maxValue: 99.99,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.GROSSPROFITRATIO,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.grossProfitRatio,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.grossProfitRatioFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT,
										width: 405,
									},
									{
										xtype: 'bcNumberField',
										//minValue: 0,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.GROSSPROFITGAP,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.grossProfitGap,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.grossProfitGapFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										format: function (value) {
											const currencySymbol = this.lookupViewModel().get('financialApprovalBaseDataSubTabRecord.' + PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.currencySymbol.name);

											return (value)
												? Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + currencySymbol)
												: null;
										},
										width: 405,
									},
									{
										xtype: 'bcNumberField',
										minValue: 0,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.CO2ICE,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.co2Ice,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										format: BC.utils.NumberUtils.formats.DECIMAL,
										width: 405,
									},
									{
										xtype: 'bcKeyValueCombo',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.FINANCIALAPPROVALCUSTOMERCATEGORY,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.financialApprovalCustomerCategory,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.customerCategoryFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										defaultBindProperty: 'selection',
										bind: {
											store: '{financialApprovalCustomerCategoryStore}'
										}
									},
									{
										xtype: 'bcKeyValueCombo',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.SALESTYPE,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.salesType,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.salesTypeFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										defaultBindProperty: 'selection',
										bind: {
											store: '{financialApprovalSalesTypeStore}'
										}
									},
									{
										xtype: 'bcKeyValueCombo',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.FINANCIALAPPROVALSTATE,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.financingType,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.financingTypeFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										defaultBindProperty: 'selection',
										bind: {
											store: '{protocolFinancingTypeStore}'
										},
										listeners: {
											select: 'onValidationTriggerFieldChange'
										}
									},
									{
										xtype: 'bcNumberField',
										minValue: 0,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.ADDITIONALF2MMARGIN,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.additionalF2mMargin,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.additionalF2mMarginFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										allowBlank: false,
										format: BC.utils.NumberUtils.formats.DECIMAL,
										listeners: {
											change: 'onValidationTriggerFieldChange'
										}
									}
								]
							},
							{
								xtype: 'container',
								width: 470,
								layout: {
									type: 'vbox'
								},
								items: [
									{
										xtype: 'bcCheckBox',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.ISCENTRALVALIDATION,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.isForcedInternationalValidation,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
									},
									{
										xtype: 'bcTextField',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.PAYMENTTERMLEADTIMETYPENAME,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.paymentTermLeadTimeTypeName,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.paymentTermLeadTimeTypeNameFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										width: 335
									},
									{
										xtype: 'bcDisplayField',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.PAYMENTTERMLEADTIMETYPE,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.paymentTermLeadTimeType,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.paymentTermLeadTimeTypeFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										width: 335
									},
									{
										xtype: 'bcNumberField',
										minValue: 0,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.PAYMENTTERMSINDAYS,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.paymentTermLeadTimeInDays,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.paymentTermLeadTimeInDaysFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										format: BC.utils.NumberUtils.formats.INTEGER,
										width: 335
									},
									{
										xtype: 'bcDisplayField',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.PAYMENTTERMSINDAYS,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.paymentTermLeadTime,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.paymentTermLeadTimeFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										width: 335
									},
									{
										xtype: 'bcNumberField',
										minValue: 0,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.PRICEGUARANTEEINMONTHS,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.priceGuaranteeInMonths,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										format: BC.utils.NumberUtils.formats.INTEGER,
										width: 335
									},
									{
										xtype: 'bcNumberField',
										minValue: 0,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.DISCOUNTGUARANTEEINMONTHS,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.discountGuaranteeInMonths,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										format: BC.utils.NumberUtils.formats.INTEGER,
										width: 335
									},
									{
										xtype: 'fieldcontainer',
										//fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.SCHEDULEDDELIVERY,
										layout: 'hbox',
										margin: '0',
										// defaults: {
										// 	width: 100
										// },
										width: 460,
										items: [
											{
												xtype: 'bcDateField',
												fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.SCHEDULEDDELIVERY,
												metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.scheduledDeliverySince,
												modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
												//bindOn: 'both',
												width: 335,
												margin: '0 10 0 0',
												bind: {
													maxValue: '{financialApprovalBaseDataSubTabRecord.scheduledDeliveryUntil}'
												}
											},
											{
												xtype: 'bcDateField',
												metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.scheduledDeliveryUntil,
												modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
												margin: '0',
												//bindOn: 'both',
												width: 100,
												bind: {
													minValue: '{financialApprovalBaseDataSubTabRecord.scheduledDeliverySince}',
												}
											}
										]
									},
									{
										xtype: 'bcBooleanCombo',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.ISINTERNATIONALCORPORATECUSTOMER,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.isInternationalCorporateCustomer,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										width: 335,
									},
									{
										xtype: 'bcBooleanCombo',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.ISINTERNATIONALLONGTERMLEASER,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.isInternationalLongTermLeaser,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										width: 335,
									},
									{
										xtype: 'bcMultiSelectorField',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.proposedSegmentFieldset.TITLE + " TREE",
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.financialApprovalCarSegmentList,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										width: 450,
										multiSelector: {
											reloadSearchStoreOnPopupExpand: true,
											bind: {
												store: '{financialApprovalCarSegmentStore}'
											},
											convertSearchRecord: function (searchRec) {
												let data = {
													id: searchRec.getId(),
													text: searchRec.get('itemName')
												};
												return this.getStore().getModel().create(data);
											},
											search: {
												xtype: 'bcMultiSelectorTreeSearch',
												field: PSAFS.modelGen.finance.approval.base.AvailableFinancialApprovalCarSegmentOTOModel.metadata.itemName.name, //SDBP.modelGen.car.CarModelSelectableTreeItemOTOModel.metadata.carModelName.name, // BCiTreeNodeOTO.getName()
												width: 300,
												minHeight: 400,
												bind: {
													store: '{availableFinancialApprovalCarSegmentTreeStore}'
												}
											},

											maxHeight: 165
										},
									},
									{
										xtype: 'bcNumberField',
										width: 450,
										minValue: 0,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.EXCHANGERATE,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.exchangeRate,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.exchangeRateFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										format: function (value) {
											const currencySymbol = this.lookupViewModel().get('financialApprovalBaseDataSubTabRecord.' + PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.exchangeCurrencySymbol.name);

											return (value)
												? Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + currencySymbol)
												: null;
										}
									}
								]
							}
						]
					},
					{
						xtype: 'container',
						width: 400,
						margin: '20 0 20 100',
						layout: {
							type: 'vbox', align: 'stretch'
						},
						items: [
							{
								xtype: 'box',
								reference: "delayedProfitabilityStudyDocumentWarning",
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForCreateOnly,
								html: '',
							},
						]
					},
				]
			},
			{
				xtype: 'container',
				width: 900,
				minHeight: 424,
				layout: {
					type: 'vbox', align: 'stretch'
				},
				items: [
					{
						xtype: 'fieldset',
						title: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.buyBackFieldset.TITLE,
						layout: {
							type: 'hbox'
						},
						items: [
							{
								xtype: 'container',
								margin: '0 20 0 0',
								layout: {
									type: 'vbox'
								},
								items: [
									{
										xtype: 'bcKeyValueCombo',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.BUYBACKTYPE,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.buybackType,
										enumName: PSAFS.EnumMetadata.finance.FinancialApprovalBuybackType.systemName,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.buybackTypeFieldPermissionLevel, // hideTrigger: true,
										forceSelection: true,
										bind: {
											store: '{financialApprovalBuybackTypeStore}'
										},
										listeners: {
											select: 'onValidationTriggerFieldChange'
										}
									},
									{
										xtype: 'bcNumberField',
										minValue: 0,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.AVERAGEMONTHLYHOLDINGCOST,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.averageMonthlyHoldingCostFieldPermissionLevel,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.averageMonthlyHoldingCost,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										allowBlank: false,
										format: function (value) {
											const currencySymbol = this.lookupViewModel().get('financialApprovalBaseDataSubTabRecord.' + PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.currencySymbol.name);

											return (value)
												? Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + currencySymbol)
												: null;
										},
										listeners: {
											change: 'onValidationTriggerFieldChange'
										}
									}
								]
							},
							{
								xtype: 'container', layout: {
									type: 'vbox'
								},
								items: [
									{
										xtype: 'container',
										//fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.ENVISAGEDRETURN,
										layout: 'hbox',
										margin: '0',
										items: [{
											xtype: 'bcDateField',
											fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.ENVISAGEDRETURN,
											metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.envisagedReturnSince,
											permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.envisagedReturnFieldPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											allowBlank: false,
											margin: '0 10 0 0',
											width: 335,
											bind: {
												maxValue: '{financialApprovalBaseDataSubTabRecord.envisagedReturnUntil}',
											},
											listeners: {
												change: 'onValidationTriggerFieldChange'
											}
										}, {
											xtype: 'bcDateField',
											metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.envisagedReturnUntil,
											permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.envisagedReturnFieldPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											allowBlank: false,
											width: 100,
											bind: {
												minValue: '{financialApprovalBaseDataSubTabRecord.envisagedReturnSince}',
											},
											listeners: {
												change: 'onValidationTriggerFieldChange'
											}
										}]
									},
									{
										xtype: 'bcNumberField',
										minValue: 0,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.MAXIMALMILEAGE,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.maximalMileage,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.maximalMileageFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										allowBlank: false,
										// bind: {
										// 	format: BC.utils.NumberUtils.formats.INTEGER + ' {financialApprovalBaseDataSubTabRecord.distanceUnitType}',
										// },
										//format: BC.utils.NumberUtils.formats.INTEGER,
										format: function (value) {
											const distanceUnitType = this.lookupViewModel().get('financialApprovalBaseDataSubTabRecord.' + PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.distanceUnitType.name);
											return (value)
												? Ext.util.Format.number(value, BC.utils.NumberUtils.formats.INTEGER + ' ' + ((Ext.isObject(distanceUnitType)) ? distanceUnitType.text : distanceUnitType))
												: null;
										},
										listeners: {
											change: 'onValidationTriggerFieldChange'
										}
									},
									{
										xtype: 'bcNumberField',
										minValue: 0,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.MINIMALRETENTIONINMONTHS,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.minimalRetentionInMonths,
										permissionLevel: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.minimalRetentionInMonthsFieldPermissionLevel,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										allowBlank: false,
										format: BC.utils.NumberUtils.formats.INTEGER,
										listeners: {
											change: 'onValidationTriggerFieldChange'
										}
									}
								]
							}
						]
					},
					{
						xtype: 'fieldset',
						title: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.risksFieldset.TITLE,
						layout: {
							type: 'hbox'
						},
						items: [
							{
								xtype: 'container',
								margin: '0 20 0 0',
								layout: {
									type: 'vbox'
								},
								items: [
									{
										xtype: 'bcBooleanCombo',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.ISLATEPAYMENTPENALTY,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.isLatePaymentPenalty,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
									},
									{
										xtype: 'bcBooleanCombo',
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.ISPAYMENTTERMS,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.isPaymentTerms,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
									}
								]
							}
						]
					},
					{
						xtype: 'fieldset',
						title: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.salesImpactFieldset.TITLE,
						layout: {
							type: 'hbox', align: 'stretch'
						},
						items: [{
							xtype: 'container',
							margin: '0 20 0 0',
							layout: {
								type: 'vbox'
							},
							items: [
								{
									xtype: 'bcLocalizedEnumCombo',
									fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.MARKETTYPE,
									metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.marketType, // hideTrigger: true,
									// queryParam: 'query',
									forceSelection: true,
									enumName: PSAFS.EnumMetadata.finance.FinancialApprovalMarketType.systemName,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
								}, {
									xtype: 'bcBooleanCombo',
									fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.ISDELIVEREDFROMINVENTORY,
									metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.isDeliveredFromInventory,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
								}, {
									xtype: 'bcBooleanCombo',
									fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.ISDECREASEOFCARS,
									metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.isDecreaseOfCars,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
								}
							]
						},
							{
								xtype: 'container', layout: {
									type: 'vbox'
								},
								items: [
									{
										xtype: 'bcNumberField',
										minValue: 0,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.TOTALCUSTOMERINVENTORY,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.totalCustomerInventory,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
									},
									{
										xtype: 'bcNumberField',
										minValue: 0,
										maxValue: 100,
										fieldLabel: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.SHAREPERBRANDINPERCENTAGE,
										metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.sharePerBrandInPercentage,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
									}
								]
							}
						]
					},
					{
						xtype: 'fieldset',
						title: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.attachmentsFieldset.TITLE,
						name: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.documentList.name,  //this "name" is here to show the dynamic tooltip
						items: [
							{
								xtype: 'bcGridPanel',
								gridConfig: null,
								sortable: false,
								sortableColumns: false,
								enableColumnMove: false,
								enableColumnResize: false,
								width: 800,
								scrollable: 'y',
								border: true,
								maxHeight: 200,
								bind: {
									store: '{financialApprovalDocumentStore}',
									selection: '{financialApprovalDocumentSelection}'
								},
								tbar: [
									PSAFS.component.Button.createButtonNew({
										text: undefined,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
										handler: 'onAddNewDocumentGridBtn',
									}),
									PSAFS.component.Button.createButtonDelete({
										text: undefined,
										modeBehavior: null,
										handler: 'onRemoveDocumentGridBtn',
										bind: {
											behavior: '{removeDocumentGridBtnBehavior}'
										}
									}),
									{
										xtype: 'bcDisplayField',
										fieldStyle: 'font-weight: bold; color: red;',
										renderer: function (value, field) {
											return '<span class="fa fa-spinner fa-spin" style="color:red; font-size:20px;"></span>&nbsp;' +
												PSAFS.i18n.text.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTab.spinner.TEXT
										},
										hidden: true,
										bind: {
											behavior: '{profitabilityStudyDocumentSpinnerBehavior}'
										},
									}

								],
								columns: function () {
									const m = PSAFS.modelGen.finance.approval.base.FinancialApprovalDocumentOTOModel.metadata,
										getCol = BC.utils.ClassicGridUtils.getColumnByType;

									return [
										getCol({
											text: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.attachmentsGrid.column.TYPE,
											metadata: m.financialApprovalDocumentType,
											cellTooltip: true,
											width: 200,
											renderer: 'financialApprovalDocumentTypeRenderer'
										}),
										getCol({
											text: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.attachmentsGrid.column.FILENAME,
											metadata: m.fileName,
											cellTooltip: true,
											renderer: 'fileNameRenderer',
											width: 200
										}),
										getCol({
											text: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.attachmentsGrid.column.CREATEDBYUSERNAME,
											metadata: m.createdByUserName,
											cellTooltip: true,
											width: 200
										}),
										getCol({
											text: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.attachmentsGrid.column.CREATEDAT,
											metadata: m.createdAt,
											cellTooltip: true,
											width: 200
										})
									];
								}
							},
							{
								xtype: 'box',
								name: 'financialApprovalDocumentStoreEmptyErrorMsg',
								bind: {
									hidden: '{financialApprovalDocumentStoreMsgHidden}'
								},
								html: '<span class="bc-allow-blank-false-mark">*</span>' + PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.attachmentsGrid.EMPTY_WARNING_MSG
							}
						]
					},
					{
						xtype: 'fieldset',
						title: PSAFS.i18n.text.view.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.fieldset.comment.TITLE,
						name: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.comment.name,  //this "name" is here to show the dynamic tooltip
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						items: [
							{
								xtype: 'bcTextArea',
								metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.comment,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
								minHeight: 100
							}
						]
					},
					{
						xtype: 'fieldset',
						title: PSAFS.i18n.text.finance.approval.detail.authorization.FinancialApprovalBaseDataSubTab.fieldset.historicalFawData.TITLE,
						name: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.financialApprovalProperties.name,  //this "name" is here to show the dynamic tooltip
						hidden: true,
						bind: {
							behavior: '{financialApprovalPropertiesFieldsetBehavior}'
						},
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						items: [
							{
								xtype: 'bcTextArea',
								metadata: PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.financialApprovalProperties,
								readOnly: true,
								minHeight: 100
							}
						]
					}
				]
			}]
	}]
});