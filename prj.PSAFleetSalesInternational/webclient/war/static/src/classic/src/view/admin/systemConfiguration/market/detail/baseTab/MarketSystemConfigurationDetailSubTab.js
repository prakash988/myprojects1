/**
 * Market System Configuration Detail - SubTab
 *
 * @author mariia.myhulia
 * @since 24.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsMarketSystemConfigurationDetailSubTab',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.NumberField',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'BC.utils.NumberUtils',
		'Ext.container.Container',
		'Ext.form.field.Display',
		'Ext.layout.container.Column',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel',
		'PSAFS.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTabController',
		'PSAFS.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTabViewModel'
	],


	viewModel: { type: 'psafsMarketSystemConfigurationDetailSubTabViewModel' },
	controller: /*  */ 'psafsMarketSystemConfigurationDetailSubTabController',

	listeners: {
		render: 'onRender',
	},

	title: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.TITLE,

	layout: {
		type: 'fit'
	},

	modeHolder: true,

	bind: {
		mode: '{subTabMode}'
	},

	scrollable: true,

	items: [{
		xtype: 'bcFormPanel',
		bindToRecord: 'marketSystemConfigurationBaseData',
		markEditableFields: true,
		scrollable: true,
		flex: 1,
		fieldDefaults: {
			labelWidth: 340,
		},
		layout: {
			type: 'column'
		},

		tbar: [
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				bind: {
					permissionLevel: '{marketSystemConfigurationBaseData.marketSystemConfigurationModificationPermissionLevel}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly

			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancelEdit',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			})
		],

		items: [
			{
				xtype: 'container',
				layout: {
					type: 'vbox'
				},
				items: [
					{
						xtype: 'bcTextField',
						fieldLabel: PSAFS.i18n.text.NAME,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.marketName,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.marketFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
					},
					{
						xtype: 'bcDisplayField',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.NSCNAME,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.nscName,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
					},
					{
						xtype: 'bcDisplayField',
						fieldLabel: PSAFS.i18n.text.customer.field.label.CURRENCY,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.currency
					},
					{
						xtype: 'bcKeyValueCombo',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.PREFERREDLANGUAGE,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.preferredLanguage,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.preferredLanguageFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						bind: {
							store: '{preferredLanguageStore}',
						},
					},
					{
						xtype: 'bcDisplayField',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.MANDANTLIST,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.mandantList,
						renderer: 'customListRenderer',
					},
					// {
					// 	xtype: 'bcDisplayField',
					// 	fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.COUNTRYLIST,
					// 	metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.countryList,
					// 	renderer: 'customListRenderer'
					// },

					// {
					// 	xtype: 'bcDisplayField',
					// 	fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.TIMEZONE,
					// 	metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.timeZone
					// },
					{
						xtype: 'bcLocalizedEnumCombo',
						enumName: PSAFS.EnumMetadata.system.DistanceUnitType.systemName,
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.DISTANCEUNITTYPE,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.distanceUnitType,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.distanceUnitTypeFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
					},
					{
						xtype: 'bcCheckBox',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.ALPHANUMERICZIPCODESUPPORTED,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.alphanumericZipCodeSupported,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.isAlphanumericZipCodeSupportedFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
					},
					{
						xtype: 'bcCheckBox',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.DSRRDISHAREDWITHCITROEN,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.dsRrdiSharedWithCitroen,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
					},
					{
						xtype: 'bcCheckBox',
						fieldLabel: PSAFS.i18n.text.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.IFDBPROTOCOLACCOUNTINGDEFINITIONDSMANDANTCODEINDEPENDENTONCITROEN,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.ifdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenFieldPermission,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
					},
					// {
					// 	xtype: 'bcDisplayField',
					// 	fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.CUSTOMERNATIONALIDENTTYPE,
					// 	metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.customerNationalIdentType
					// },
					{
						xtype: 'bcTextField',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.CUSTOMERNATIONALIDENTNAME,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.customerNationalIdentName,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.customerNationalIdentNameFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
					},
					{
						xtype: 'bcCheckBox',
						fieldLabel: EXT.i18n.Localizator.createKey(PSAFS, '$$view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.fieldLabel.multiMandantProtocolCreationSupported||Multi brand protocol creation##'),
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.multiMandantProtocolCreationSupported,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.isMultiMandantProtocolCreationSupportedFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						margin: '2 0 0 0'

					},
					{
						xtype: 'bcCheckBox',
						fieldLabel: EXT.i18n.Localizator.createKey(PSAFS, '$$view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.fieldLabel.defaultDiscountGeneratedInProtocolSolicitation||Add all BC-models to Solicitation Request##'),
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.defaultDiscountGeneratedInProtocolSolicitation,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.isDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						margin: '2 0 0 0'

					},
					{
						xtype: 'bcNumberField',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.PROTOCOLREMAININGDAYSTHRESHOLD,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.protocolRemainingDaysThreshold,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.protocolRemainingDaysThresholdFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
					},
					{
						xtype: 'bcNumberField',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.CUSTOMERWITHOUTPROTOCOLINDAYS,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.customerWithoutProtocolInDays,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.customerWithoutProtocolInDaysFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
					},
					{
						xtype: 'bcNumberField',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.scoringPointsValidityInDays.numberField.FIELDLABEL,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.scoringPointsValidityInDays,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.scoringPointsValidityInDaysFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						minValue: 1,
						format: BC.utils.NumberUtils.formats.INTEGER +  ' days'
					},
					{
						xtype: 'displayfield',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.solicitationAnalysisPeriod.displayField.FIELDLABEL,
					},
					{
						xtype: 'bcNumberField',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.shortTermSolicitationAnalysisInDays.numberField.FIELDLABEL,
						labelWidth: 324,
						margin: '0 0 0 16',
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.shortTermSolicitationAnalysisInDays,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.shortTermSolicitationAnalysisInDaysFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						minValue: 1,
						format: BC.utils.NumberUtils.formats.INTEGER +  ' days'
					},
					{
						xtype: 'bcNumberField',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.longTermSolicitationAnalysisInDays.numberField.FIELDLABEL,
						labelWidth: 324,
						margin: '0 0 0 16',
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.longTermSolicitationAnalysisInDays,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.longTermSolicitationAnalysisInDaysFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						minValue: 1,
						format: BC.utils.NumberUtils.formats.INTEGER +  ' days'
					},
					{
						xtype: 'bcCheckBox',
						fieldLabel: EXT.i18n.Localizator.createKey(PSAFS, '$$view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.fieldLabel.scoringToolProtocolSolicitationDocumentMandatory||Scoring Tool: Attachment mandatory##'),
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.scoringToolProtocolSolicitationDocumentMandatory,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.isScoringToolProtocolSolicitationDocumentMandatoryFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						margin: '2 0 0 0'
					},
					{
						xtype: 'bcCheckBox',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.DVLASUPPORTED,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.dvlaSupported,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.isDvlaSupportedFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						margin: '2 0 0 0'
					},
					{
						xtype: 'bcCheckBox',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.CAPREFERENCESUPPORTED,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.capReferenceSupported,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.capReferenceSupported,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
					},
					{
						xtype: 'bcCheckBox',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.C1STCUSTOMERMANAGEMENTSUPPORTED,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.c1stCustomerManagementSupported,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
					},
					{
						xtype: 'bcCheckBox',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.PROTOCOLMANAGEMENTSUPPORTED,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.protocolManagementSupported,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.isProtocolManagementSupportedFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						listeners: {
							change: 'onProtocolManagementSupportedChanged'
						},
					},
					{
						xtype: 'bcCheckBox',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.FINANCIALAPPROVALSUPPORTED,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.financialApprovalSupported,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.isFinancialApprovalSupportedFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
					},
					{
						xtype: 'bcCheckBox',
						fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTab.LOGINENABLED,
						metadata: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.loginEnabled,
						permissionLevel: PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel.metadata.isLoginEnabledFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
					},
				]
			},

		]

	}]
});