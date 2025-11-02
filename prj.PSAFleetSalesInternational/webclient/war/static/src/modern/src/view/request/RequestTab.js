/**
 * Request Tab
 *
 * @author bretislav.kindl
 * @since 19.08.2022
 */
Ext.define('PSAFS.view.request.RequestTab', {
	extend: 'PSAFS.component.AbstractView',
	alias: 'widget.psafsRequestTab',

	requires: [
		'BC.field.Checkbox',
		'BC.field.DisplayField',
		'BC.field.TextArea',
		'BC.form.FormPanel',
		'BC.utils.CommonUtils',
		'BC.utils.LinkUtils',
		'BC.utils.NumberUtils',
		'Ext.layout.HBox',
		'Ext.panel.Collapser', //used for collapse functionality
		'Ext.util.Format',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel',
		'PSAFS.view.request.RequestTabController',
		'PSAFS.view.request.RequestTabViewModel'
	],


	viewModel: {
		type: 'psafsRequestTabModel'
	},

	controller: 'psafsRequestTabController',

	title: 'Request',
	bind: {
		title: '{title}'
	},

	listeners: {
		initialize: 'onRefresh'
	},

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'requestData',
			defaults: {
				xtype: 'panel',
				ui: 'request-list-header',
				collapsible: {
					collapsed: true,
					direction: 'top',
					animation: null,
					tool: {
						xtype: 'tool',
						docked: 'left',
						weight: 900
					}
				},
				titleCollapse: true,
				defaults: {
					xtype: 'bcDisplayField',
					readOnly: true,
					style: 'font-weight: bold;',
					ui: ['request-list-displayfield', 'request-list-field', 'request-checkboxfield', 'request-textfield'],
					margin: '0 0 0 35'
				}
			},
			fieldDefaults: {
				labelWidth: 300
			},
			items: [
				{
					title: PSAFS.i18n.text.view.request.RequestTab.fieldSet.fleet_details.TITLE,
					items: [
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.CUSTOMERCODE,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.customerCode
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.CUSTOMERLEGALNAME,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.customerLegalName
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.PROTOCOLCODE,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.protocolCode
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.ZIPANDCITY,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.zipAndCity
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.CUSTOMERNATIONALIDENT,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.customerNationalIdent
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.PROFITABILITYSTUDYCREATEDAT,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.profitabilityStudyCreatedAt
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.MARKET,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.market
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.MANDANT,
							renderer: BC.utils.CommonUtils.keyValueItemRenderer(),
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.mandant
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.RESPONSIBLEUSERNAME1,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.responsibleUserName
						}
					]
				},
				{
					title: PSAFS.i18n.text.view.request.RequestTab.fieldSet.keyData.TITLE,
					items: [
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.PROFITABILITYSTUDYCODE,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.profitabilityStudyCode
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.CARUTILIZATIONTYPE,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.carUtilizationType
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.TOTALCARCOUNT,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.totalCarCount
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.BEVPERCENTAGE,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.bevPercentage,
							format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT,
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.PHEVPERCENTAGE,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.phevPercentage,
							format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT,
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.GROSSPROFITPERCAR,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.grossProfitPerCar,
							renderer: function (value) {
								const currencySymbol = this.lookupViewModel().get('requestData.' + PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.currencySymbol.name);

								return (value)
									? Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + currencySymbol)
									: null;
							},
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.GROSSPROFITRATIO,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.grossProfitRatio,
							format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.GROSSPROFITGAP,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.grossProfitGap,
							renderer: function (value) {
								const currencySymbol = this.lookupViewModel().get('requestData.' + PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.currencySymbol.name);

								return (value)
									? Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + currencySymbol)
									: null;
							},
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.CO2ICE,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.co2Ice
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.FINANCIALAPPROVALCUSTOMERCATEGORY,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.financialApprovalCustomerCategory
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.SALESTYPE,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.salesType
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.FINANCINGTYPE,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.financingType
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.ADDITIONALF2MMARGIN,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.additionalF2mMargin,
						},
						{
							xtype: 'bcCheckBox',
							label: PSAFS.i18n.text.view.request.RequestTab.field.ISFORCEDINTERNATIONALVALIDATION,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.isForcedInternationalValidation,
							disabled: true
						},
						{
							label: BC.i18n.Localizator.createKey(PSAFS, "$$view.request.RequestTab.field.paymenttermleadtimetypename||Payment term type##"),
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.effectivePaymentTermLeadTimeTypeName,
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.PAYMENTTERMSINDAYS,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.effectivePaymentTermLeadTimeInDays,
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.PRICEGUARANTEEINMONTHS1,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.priceGuaranteeInMonths,
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.DISCOUNTGUARANTEEINMONTHS,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.discountGuaranteeInMonths,
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.delivery_schedule.TITLE,
							bind: {
								value: '{scheduledDeliveryValue}'
							}
						},
						{
							xtype: 'bcCheckBox',
							label: PSAFS.i18n.text.view.request.RequestTab.field.ISCORPORATECUSTOMER,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.isCorporateCustomer,
							disabled: true
						},
						{
							xtype: 'bcCheckBox',
							label: PSAFS.i18n.text.view.request.RequestTab.field.ISINTERNATIONALLONGTERMLEASER,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.isInternationalLongTermLeaser,
							disabled: true
						},
						{
							xtype: 'bcTextArea',
							label: PSAFS.i18n.text.view.request.RequestTab.field.FINANCIALAPPROVALCARSEGMENTLIST,
							bind: {
								data: '{requestData.financialApprovalCarSegmentList}'
							},
							tpl: new Ext.XTemplate(
								'<tpl for=".">',
								'<p style="font-size: 16px; font-weight: 900;">{text}</p>',
								'</tpl>'
							),
							listeners: {
								updatedata: 'onFinancialApprovalCarSegmentListDataUpdate'
							}
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.EXCHANGERATE1,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.exchangeRate,
							renderer: function (value) {
								const currencySymbol = this.lookupViewModel().get('requestData.' + PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.currencySymbol.name);

								return (value)
									? Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + currencySymbol)
									: null;
							},
						},
						{
							xtype: 'bcTextArea',
							label: PSAFS.i18n.text.view.request.RequestTab.field.COMMENT,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.comment,
						}
					]
				},
				{
					title: PSAFS.i18n.text.view.request.RequestTab.fieldSet.buy_back.TITLE,
					items: [
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.BUYBACKTYPE,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.buybackType
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.AVERAGEMONTHLYHOLDINGCOST,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.averageMonthlyHoldingCost
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.MAXIMALMILEAGE,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.maximalMileage
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.MINIMALRETENTIONINMONTHS,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.minimalRetentionInMonths
						},
						{
							xtype: 'bcCheckBox',
							label: PSAFS.i18n.text.view.request.RequestTab.field.ISPAYMENTTERMS,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.isPaymentTerms,
							disabled: true
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.envisagedReturn.TITLE,
							bind: {
								value: '{envisagedReturnValue}'
							}
						}
					]
				},
				{
					title: PSAFS.i18n.text.view.request.RequestTab.fieldSet.contractual_risks.TITLE,
					items: [
						{
							xtype: 'bcCheckBox',
							label: PSAFS.i18n.text.view.request.RequestTab.field.ISLATEPAYMENTPENALTY,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.isLatePaymentPenalty,
							disabled: true
						},
						{
							xtype: 'bcCheckBox',
							label: PSAFS.i18n.text.view.request.RequestTab.field.ISPAYMENTTERMS,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.isPaymentTerms,
							disabled: true
						}
					]
				},
				{
					title: PSAFS.i18n.text.view.request.RequestTab.fieldSet.salesImpact.TITLE,
					items: [
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.MARKETTYPE,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.marketType
						},
						{
							xtype: 'bcCheckBox',
							label: PSAFS.i18n.text.view.request.RequestTab.field.ISDELIVEREDFROMINVENTORY,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.isDeliveredFromInventory,
							disabled: true
						},
						{
							xtype: 'bcCheckBox',
							label: PSAFS.i18n.text.view.request.RequestTab.field.ISDECREASEOFCARS,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.isDecreaseOfCars,
							disabled: true
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.TOTALCUSTOMERINVENTORY,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.totalCustomerInventory
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.SHAREPERBRANDINPERCENTAGE,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.sharePerBrandInPercentage
						}
					]
				},
				{
					title: PSAFS.i18n.text.view.request.RequestTab.fieldSet.approvalWorkflow.TITLE,
					reference: 'authorizationRankingGroupListPanel',
					items: []
				},
				{
					title: PSAFS.i18n.text.view.request.RequestTab.fieldSet.QA.TITLE,
					reference: 'financialApprovalRequestListPanel',
					items: []
				},
				{
					title: PSAFS.i18n.text.view.request.RequestTab.fieldSet.requestDetails.TITLE,
					items: [
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.FINANCIALAPPROVALTYPENAME,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.financialApprovalTypeName
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.AUTHORIZATIONTYPE,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.authorizationType
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.AUTHORIZATIONRANKING,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.authorizationRanking
						},
						{
							label: PSAFS.i18n.text.view.request.RequestTab.field.AUTHORIZATIONGROUPNAME,
							metadata: PSAFS.modelGen.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTOModel.metadata.authorizationGroupName
						}
					]
				},
				{
					title: PSAFS.i18n.text.view.request.RequestTab.fieldSet.requestDecision.TITLE,
					collapsed: false,
					collapsible: false,
					reference: 'requestDecisionBtnPanel',
					hidden: true,
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'button',
							ui: 'decline alt round',
							text: PSAFS.i18n.text.view.request.RequestTab.button.DISAPPROVEREQUEST,
							handler: 'disapproveRequest'
						},
						{
							xtype: 'button',
							ui: 'confirm alt round',
							text: PSAFS.i18n.text.view.request.RequestTab.button.APPROVEREQUEST,
							handler: 'approveRequest'
						}
					]
				}
			]
		}
	]
}, function (Class) {
	BC.utils.LinkUtils.registerNamedLink(PSAFS.EnumMetadata.system.ViewType.constants.FINANCIAL_APPROVAL_DETAIL.name, function (idFAA) {
		PSAFS.component.main.MainBodyBar.openView({
			xtype: Class.xtype,
			viewModel: {
				data: {
					financialApprovalAuthorizationId: idFAA
				}
			}
		});
	})
});