/**
 * Financial Approval Authorization Rule - Dialog
 *
 * @author petr.darbujan
 * @since 07.07.2022
 */
Ext.define('PSAFS.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsFinancialApprovalAuthorizationRuleDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.component.multiselector.MultiSelectorField',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBuybackRestrictionsOTOModel',
		'PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleDetailOTOModel',
		'PSAFS.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialogController',
		'PSAFS.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialogViewModel',
		'PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleBoolean',
		'PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleIntegerRestrictions',
		'PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleMandantRestriction',
		'PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleVolumeMandantRestriction'
	],

	uses: [
		'BC.utils.MessageUtils',
		'PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleBigDecimalRestriction',
		'PSAFS.view.finance.approval.authorizationRule.dialog.fragment.AuthorizationRuleGcrvMandantRestriction'
	],

	viewModel: { type: 'psafsFinancialApprovalAuthorizationRuleDialogViewModel' },
	controller: /*  */ 'psafsFinancialApprovalAuthorizationRuleDialogController',

	width: 1060,
	minHeight: 130,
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
		bindToRecord: 'authorizationRuleDetail',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onDelete',
				bind: {
					permissionLevel: '{authorizationRuleDetail.' + PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleDetailOTOModel.metadata.financialApprovalAuthorizationRuleDeletionPermissionLevel.name + '}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				bind: {
					permissionLevel: '{authorizationRuleDetail.' + PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleDetailOTOModel.metadata.financialApprovalAuthorizationRuleModificationPermissionLevel.name + '}'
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
			//align: 'stretch'
		},

		fieldDefaults: {
			labelWidth: 170,
		},


		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.field.financialApprovalCustomerCategory.LABEL,
				metadata: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleDetailOTOModel.metadata.financialApprovalCustomerCategory,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewAndEdit,
				//defaultBindProperty: 'selection',
				forceSelection: true,
				bind: {
					modeBehavior: '{commonFieldsModeBehavior}',
					store: '{customerCategoryStore}'
				},
				hidden: true,
				width: 534
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.field.authorizationRuleType.LABEL,
				metadata: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleDetailOTOModel.metadata.authorizationRuleType,
				enumName: PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationRuleType.systemName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewAndEdit,
				forceSelection: true,
				listeners: {
					select: 'onAuthorizationRuleTypeSelect'
				},
				width: 534
			},
			{
				xtype: 'bcMultiSelectorField',
				fieldLabel: PSAFS.i18n.text.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.field.marketList.LABEL,
				metadata: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleDetailOTOModel.metadata.marketList,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				hidden: true,
				bind: {
					modeBehavior: '{commonFieldsModeBehavior}'
				},
				listeners: {
					change: 'onMarketListChange'
				},
				width: 534,
				margin: '6 0',
				multiSelector: {
					reloadSearchStoreOnPopupExpand: true,
					bind: {
						store: '{marketStore}'
					},

					selectToolConfig: {
						handler: function (button) {
							const controller = button.lookupController();

							if (!controller.areRestrictionsValid()) {
								BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.RESTRICTIONS_HAVE_TO_BE_VALID);
								return;
							}
							button.multiSelector.selectDefaultHandler(button);
						},
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
					},

					search: {
						bind: {
							store: '{searchMarketStore}'
						}
					},
					height: 120,
				},
				height: 120,
			},

			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.field.authorizationRuleName.LABEL,
				metadata: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleDetailOTOModel.metadata.authorizationRuleName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				bind: {
					modeBehavior: '{commonFieldsModeBehavior}'
				},
				hidden: true,
				width: 534
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.field.AUTHORIZATIONRULESTATE,
				metadata: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleDetailOTOModel.metadata.authorizationRuleState,
				enumName: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleDetailOTOModel.metadata.authorizationRuleState.dataType,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					modeBehavior: '{commonFieldsModeBehavior}'
				},
				hidden: true,
				width: 534
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: PSAFS.i18n.text.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.field.FINANCINGTYPE,
				metadata: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleDetailOTOModel.metadata.financingType,
				enumName: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleDetailOTOModel.metadata.financingType.dataType,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					modeBehavior: '{commonFieldsModeBehavior}'
				},
				hidden: true,
				width: 534
			},

			// VOLUME ----------------------------------------------------------------------------------------------------------- */
			{
				xtype: 'fieldcontainer',
				fieldLabel: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.VALID_FOR_BRANDS,
				labelStyle: 'vertical-align: top; padding-top: 5px',
				authorizationRuleType: PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationRuleType.constants.VOLUME.name,
				hidden: true,
				margin: '10 0',
				layout: {
					type: 'hbox'
				},

				items: [
					{
						xtype: 'psafsAuthorizationRuleVolumeMandantRestriction',
						title: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.PASSENGER_CAR,
						subTitle: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.CRITERIA_VALUES,
						listType: 'passengerCarMandantRestrictionList',
						bind: {
							value: '{authorizationRuleDetail.volumeRestrictions.passengerCarMandantRestrictionList}'
						},
						margin: '0 40 0 0'
					},
					{
						xtype: 'psafsAuthorizationRuleVolumeMandantRestriction',
						title: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.COMERCIAL_CARLCV,
						subTitle: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.CRITERIA_VALUES,
						listType: 'commercialCarMandantRestrictionList',
						bind: {
							value: '{authorizationRuleDetail.volumeRestrictions.commercialCarMandantRestrictionList}'
						}
					}
				]
			},

			// GCRV ----------------------------------------------------------------------------------------------------------- */
			{
				xtype: 'fieldcontainer',
				fieldLabel: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.GCRV_CRITERIA_VALUE_LABEL,
				labelStyle: 'vertical-align: top; padding-top: 5px',
				authorizationRuleType: PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationRuleType.constants.GCRV.name,
				hidden: true,
				margin: '10 0',
				layout: {
					type: 'vbox'
				},

				items: [
					{
						xtype: 'psafsAuthorizationRuleBigDecimalRestriction',
						listType: 'gcrvAmountRestriction',
						bind: {
							currencySymbol: '{authorizationRuleDetail.currencySymbol}',
							value: '{authorizationRuleDetail.gcrvRestrictions.gcrvAmountRestriction}'
						},
						margin: '0 40 0 0'
					},
					{
						xtype: 'psafsAuthorizationRuleBigDecimalRestriction',
						listType: 'gcrvPercentageRestriction',
						bind: {
							value: '{authorizationRuleDetail.gcrvRestrictions.gcrvPercentageRestriction}'
						}
					},
					{
						xtype: 'psafsAuthorizationRuleBigDecimalRestriction',
						listType: 'gcrvGapRestriction',
						bind: {
							currencySymbol: '{authorizationRuleDetail.currencySymbol}',
							value: '{authorizationRuleDetail.gcrvRestrictions.gcrvGapRestriction}'
						},
						margin: '0 40 0 0'
					}
				]
			},


			{
				xtype: 'fieldcontainer',
				fieldLabel: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.VALID_FOR_BRANDS,
				labelStyle: 'vertical-align: top; padding-top: 5px',
				authorizationRuleType: PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationRuleType.constants.GCRV.name,
				hidden: true,
				margin: '10 0',
				layout: {
					type: 'hbox'
				},

				items: [
					{
						xtype: 'psafsAuthorizationRuleGcrvMandantRestriction',
						title: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.PASSENGER_CAR,
						subTitle: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.EXCLUSION_NOTE,
						listType: 'passengerCarMandantRestrictionList',
						bind: {
							value: '{authorizationRuleDetail.gcrvRestrictions.passengerCarMandantRestrictionList}'
						},
						margin: '0 40 0 0'
					},
					{
						xtype: 'psafsAuthorizationRuleGcrvMandantRestriction',
						title: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.COMERCIAL_CARLCV,
						subTitle: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.EXCLUSION_NOTE,
						listType: 'commercialCarMandantRestrictionList',
						bind: {
							value: '{authorizationRuleDetail.gcrvRestrictions.commercialCarMandantRestrictionList}'
						}
					}
				]
			},

			// BUYBACK ----------------------------------------------------------------------------------------------------------- */
			{
				xtype: 'fieldcontainer',
				fieldLabel: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.BUYBACK_CRITERIA_VALUE_LABEL,
				labelStyle: 'vertical-align: top; padding-top: 5px',
				authorizationRuleType: PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationRuleType.constants.BUYBACK.name,
				hidden: true,
				margin: '10 0',
				layout: {
					type: 'vbox'
				},

				items: [
					{
						xtype: 'psafsAuthorizationRuleBoolean',
						boxLabel: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.buyback.BOXLABEL,
						name: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBuybackRestrictionsOTOModel.metadata.buyback.name,
						bind: {
							value: '{authorizationRuleDetail.buybackRestrictions.buyback}'
						}
					},
					{
						xtype: 'psafsAuthorizationRuleIntegerRestrictions',
						boxLabel: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.minimalRetentionInMonths.BOXLABEL,
						unit: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.minimalRetentionInMonths.UNIT,
						name: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBuybackRestrictionsOTOModel.metadata.minimalRetentionInMonths.name,
						bind: {
							value: '{authorizationRuleDetail.buybackRestrictions.minimalRetentionInMonths}'
						}
					},
					{
						xtype: 'psafsAuthorizationRuleIntegerRestrictions',
						boxLabel: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.maximalMileage.BOXLABEL,
						unit: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.maximalMileage.UNIT,
						name: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBuybackRestrictionsOTOModel.metadata.maximalMileage.name,
						bind: {
							value: '{authorizationRuleDetail.buybackRestrictions.maximalMileage}'
						}
					},
					{
						xtype: 'psafsAuthorizationRuleIntegerRestrictions',
						boxLabel: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.iceCarCount.BOXLABEL,
						unit: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.iceCarCount.UNIT,
						name: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBuybackRestrictionsOTOModel.metadata.iceCarCount.name,
						bind: {
							value: '{authorizationRuleDetail.buybackRestrictions.iceCarCount}'
						}
					},
					{
						xtype: 'psafsAuthorizationRuleIntegerRestrictions',
						boxLabel: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.levCarCount.BOXLABEL,
						unit: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.levCarCount.UNIT,
						name: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBuybackRestrictionsOTOModel.metadata.levCarCount.name,
						bind: {
							value: '{authorizationRuleDetail.buybackRestrictions.levCarCount}'
						}
					},
					{
						xtype: 'psafsAuthorizationRuleIntegerRestrictions',
						boxLabel: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.totalCarCount.BOXLABEL,
						unit: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.totalCarCount.UNIT,
						name: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBuybackRestrictionsOTOModel.metadata.totalCarCount.name,
						bind: {
							value: '{authorizationRuleDetail.buybackRestrictions.totalCarCount}'
						}
					}

				]
			},

			{
				xtype: 'fieldcontainer',
				fieldLabel: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.VALID_FOR_BRANDS,
				labelStyle: 'vertical-align: top; padding-top: 5px',
				authorizationRuleType: PSAFS.EnumMetadata.finance.FinancialApprovalAuthorizationRuleType.constants.BUYBACK.name,
				hidden: true,
				margin: '10 0',
				layout: {
					type: 'hbox'
				},

				items: [
					{
						xtype: 'psafsAuthorizationRuleMandantRestriction',
						title: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.PASSENGER_CAR,
						listType: 'passengerCarMandantRestrictionList',
						name: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBuybackRestrictionsOTOModel.metadata.passengerCarMandantRestrictionList.name,
						bind: {
							value: '{authorizationRuleDetail.buybackRestrictions.passengerCarMandantRestrictionList}'
						},
						margin: '0 40 0 0'
					},
					{
						xtype: 'psafsAuthorizationRuleMandantRestriction',
						title: PSAFS.i18n.text.view.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.COMERCIAL_CARLCV,
						listType: 'commercialCarMandantRestrictionList',
						name: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleBuybackRestrictionsOTOModel.metadata.commercialCarMandantRestrictionList.name,
						bind: {
							value: '{authorizationRuleDetail.buybackRestrictions.commercialCarMandantRestrictionList}'
						}
					}
				]
			},


			{
				xtype: 'bcTextArea',
				fieldLabel: PSAFS.i18n.text.finance.approval.authorizationRule.dialog.FinancialApprovalAuthorizationRuleDialog.field.authorizationRuleDescription.LABEL,
				metadata: PSAFS.modelGen.finance.approval.authorization.rule.FinancialApprovalAuthorizationRuleDetailOTOModel.metadata.description,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				labelStyle: 'vertical-align: top; padding-top: 5px',
				minHeight: 80,
				bind: {
					modeBehavior: '{commonFieldsModeBehavior}'
				},
				hidden: true,
				width: '100%'
			},
		]
	}


});