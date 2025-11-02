/**
 * Market Mandant System Configuration Detail
 *
 * @author mariia.myhulia
 * @since 14.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsMarketMandantSystemConfigurationDetail',

	requires: [
		'BC.component.Button',
		'BC.component.form.CheckBox',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.NumberField',
		'BC.component.multiselector.MultiSelectorField',
		'BC.utils.BehaviorUtils',
		'BC.utils.NumberUtils',
		'Ext.container.Container',
		'Ext.form.field.Display',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel',
		'PSAFS.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetailController',
		'PSAFS.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetailModel'
	],

	viewModel: { type: 'psafsMarketMandantSystemConfigurationDetailModel' },
	controller: 'psafsMarketMandantSystemConfigurationDetailController',

	title: PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.TITLE,

	//width: 860,
	minHeight: 250,
	modal: true,
	modeHolder: true,
	bind: {
		mode: '{dialogMode}',
		title: '{dialogTitle}'
	},
	listeners: {
		render: 'onRefresh'
	},


	form: {
		bindToRecord: 'marketMandantDetail',
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				bind: {
					permissionLevel: '{marketMandantDetail.' + PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.marketMandantSystemConfigurationModificationPermissionLevel.name + '}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancelEdit',
			}),
			PSAFS.component.Button.createButtonClose({
				handler: function () {
					this.up('bcFormDialogWindow').destroy();
				}
			})
		],

		layout: {
			type: 'vbox'
		},

		fieldDefaults: {
			labelWidth: 320,
		},
		items: [

			{
				xtype: 'container',
				layout: {
					type: 'hbox'
				},
				items: [
					{
						xtype: 'bcKeyValueCombo',
						fieldLabel: PSAFS.i18n.text.MARKET,
						metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.market,
						permissionLevel: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.marketFieldPermissionLevel,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						defaultBindProperty: 'selection',
						hidden: true,
						listeners: {
							select: 'onMarketSelect'
						},
						bind: {
							store: '{marketStore}'
						},
						queryCaching: false,
						queryParam: 'query',
						minChars: 2,
						forceSelection: true,
					},
				]
			},
			{

				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.BRAND,
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.mandant,
				permissionLevel: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.mandantFieldPermissionLevel,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				defaultBindProperty: 'selection',
				hidden: true,
				listeners: {
					select: 'onMandantSelect'
				},
				bind: {
					store: '{mandantStore}'
				},
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.ISPROTOCOLMANAGEMENTSUPPORTED,
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.protocolManagementSupported,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.isProtocolManagementSupportedFieldPermissionLevel,
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.ISLOCALPROTOCOLACCESSIBLEFORALLDEALERS,
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.localProtocolAccessibleForAllDealers,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.ISNATIONALPROTOCOLEXPORTEDASLOCAL,
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.nationalProtocolExportedAsLocal,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
			},
			{
				xtype: 'bcMultiSelectorField',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.centralAccountActorTypeList.FIELDLABEL,
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.centralAccountActorTypeList,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.centralAccountActorTypeFieldPermissionLevel,
				margin: '5 0 0 0',
				multiSelector: {
					reloadSearchStoreOnPopupExpand: true,
					width: 170,
					bind: {
						store: '{centralAccountActorTypeListStore}'
					},
					selectToolConfig: BC.component.Button.createButtonChoose({
						formLine: true,
					}),
					search: {
						bind: {
							store: '{availableCentralAccountActorTypeListStore}'
						}
					},
					height: 100,
					maxHeight: 250
				}
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.ISREGULARINITEXPORTSUPPORTED,
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.regularInitExportSupported,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
			},
			{
				xtype: 'bcNumberField',
				fieldLabel: PSAFS.i18n.text.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.FTEXPORTTERMINATEDPROTOCOLSTHRESHOLDINMONTHS,
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.ftExportTerminatedProtocolsThresholdInMonths,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.ftExportTerminatedProtocolsThresholdInMonthsFieldPermissionLevel
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.FINANCIALAPPROVALSUPPORTED,
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.financialApprovalSupported,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.isFinancialApprovalSupportedFieldPermissionLevel,
				listeners: {
					change: 'onChange',
				}
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.PROFITABILITYSTUDYMANDATORYFORFINANCIALAPPROVAL,
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.profitabilityStudyMandatoryForFinancialApproval,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.isProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel
			},
			{
				xtype: 'bcNumberField',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.FINANCIALAPPROVALOPINIONAUTHORIZATIONEXPIRATIONINHOURS,
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.financialApprovalOpinionAuthorizationExpirationInHours,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.financialApprovalOpinionAuthorizationExpirationInHoursFieldPermissionLevel
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.PASSENGERCARSUPPORTED,
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.passengerCarSupported,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.isPassengerCarSupportedFieldPermissionLevel
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.COMMERCIALCARSUPPORTED,
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.commercialCarSupported,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.isCommercialCarSupportedFieldPermissionLevel
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.scoringToolSupported.checkbox.FIELDLABEL,
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.scoringToolSupported,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.isScoringToolSupportedFieldPermissionLevel,
				listeners: {
					change: 'onChange',
				}
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.scoringToolSupportedForAllDealers.checkbox.FIELDLABEL,
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.scoringToolSupportedForAllDealers,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.isScoringToolSupportedForAllDealersFieldPermissionLevel,
				listeners: {
					change: 'onChange',
				}
			},
			{
				xtype: 'displayfield',
				fieldLabel: PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.displayfield.FIELDLABEL
			},
			{
				xtype: 'bcNumberField',
				fieldLabel: '- ' + PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.maxAutomaticSolicitationCarPoolsRatioThreshold.numberField.FIELDLABEL + ' >=',
				labelStyle: 'padding-left: 10px !important;',
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.maxAutomaticSolicitationCarPoolsRatioThreshold,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.maxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel,
				format: BC.utils.NumberUtils.formats.INTEGER_PERCENT,
				allowBlank: false,
				listeners: {
					change: 'onChange',
				}
			},
			{
				xtype: 'bcNumberField',
				fieldLabel: '- ' + PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.maxAutomaticSolicitationCarPoolCarCountRatioThreshold.numberField.FIELDLABEL + ' >=',
				labelStyle: 'padding-left: 10px !important;',
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.maxAutomaticSolicitationCarPoolCarCountRatioThreshold,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.maxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel,
				format: BC.utils.NumberUtils.formats.INTEGER_PERCENT,
				allowBlank: false,
				listeners: {
					change: 'onChange',
				}
			},
			{
				xtype: 'bcNumberField',
				fieldLabel: '- ' + PSAFS.i18n.text.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetail.minAutomaticSolicitationCarCountThreshold.numberField.FIELDLABEL,
				labelStyle: 'padding-left: 10px !important;',
				metadata: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.minAutomaticSolicitationCarCountThreshold,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				permissionLevel: PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationDetailOTOModel.metadata.minAutomaticSolicitationCarCountThresholdFieldPermissionLevel,
				format: BC.utils.NumberUtils.formats.INTEGER,
				allowBlank: false,
					listeners: {
						change: 'onChange',
					}
			}
		]
	}

});