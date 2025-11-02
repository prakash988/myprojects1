/**
 * Profitability Study Car Model Dialog
 *
 * @author bretislav.kindl
 * @since 13.01.2022
 */
Ext.define('PSAFS.view.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProfitabilityStudyCarModelDialog',

	requires: [
		'BC.component.form.DisplayField',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel',
		'PSAFS.view.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialogController',
		'PSAFS.view.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialogViewModel'
	],


	viewModel: { type: 'psafsProfitabilityStudyCarModelDialogViewModel' },
	controller: 'psafsProfitabilityStudyCarModelDialogController',

	listeners: {
		render: 'onRefresh'
	},

	title: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.TITLE,
	bind:{
		title: '{dialogTitle}'
	},
	scrollable: true,
	modal: true,
	width: 1200,
	height: 600,
	closable: false,

    form:{
		margin: 0,
		padding: 0,
		trackResetOnLoad: true,
		bindToRecord: 'dialogData',
		bbar: [
			'->',
			PSAFS.component.Button.createButtonClose({
				handler: 'onClose'
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		fieldDefaults: {
			labelWidth: 300
		},
		defaults: {
			defaults:{
				flex: 1
			},
		},
		items: [
			{
				xtype: 'container',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				padding: '0 0 10 0',
				items:[
					{
						xtype: 'container',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						padding: '0 15 0 0',
						defaults: {
							xtype: 'bcDisplayField',
							labelStyle: 'font-weight: bold;'
						},
						items: [
							{
								fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.f2mRestMargin.LABEL,
								metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.f2mRestMargin,
								tooltip: true,
								renderer: 'renderPercentage'
							},
							{
								fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.f2mRestMarginAmount.LABEL,
								metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.f2mRestMarginAmount,
								tooltip: true,
								renderer: 'renderPrice'
							}
						]
					},
					{
						xtype: 'container',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						defaults: {
							xtype: 'bcDisplayField',
							labelStyle: 'font-weight: bold;'
						},
						padding: '0 0 0 10',
						items: [
							{
								fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.estimatedRbcvPerCarPercentage.LABEL,
								metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.estimatedRbcvPerCarPercentage,
								tooltip: true,
								renderer: 'renderPercentage'
							},
							{
								fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.estimatedRbcvPerCarAmount.LABEL,
								metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.estimatedRbcvPerCarAmount,
								tooltip: true,
								renderer: 'renderPrice'
							},
							{
								fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.targetedRbcvPerCarAmount.LABEL,
								metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.targetedRbcvPerCarAmount,
								tooltip: true,
								renderer: 'renderPrice'
							}
						]
					}
				]
			},
			{
				xtype: 'container',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'container',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						padding: '0 15 0 0',
						items:[
							{
								xtype: 'fieldset',
								title: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.buyback.TITLE,
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								defaults: {
									xtype: 'bcDisplayField'
								},
								items:[
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.minimalRetentionInMonths.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.minimalRetentionInMonths,
										tooltip: true,
										renderer: 'renderMonth'
									},
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.maximalMileage.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.maximalMileage,
										tooltip: true,
										renderer: 'renderDistanceUnit'
									},
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.residualValue.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.residualValuePercentage,
										tooltip: true,
										renderer: 'renderPercentage'
									},
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.specificDegradation.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.specificDegradation,
										tooltip: true,
										renderer: 'renderPercentage'
									},
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.originallyForecastedPrice.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.originallyForecastedPrice,
										tooltip: true,
										renderer: 'renderPrice'
									},
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.provisionAmount.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.provisionAmount,
										tooltip: true,
										renderer: 'renderPrice'
									},
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.provisionPercentage.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.provisionPercentage,
										tooltip: true,
										renderer: 'renderPercentage'
									}
								]
							},
							{
								xtype: 'fieldset',
								title: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.varied_price.TITLE,
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								defaults: {
									xtype: 'bcDisplayField'
								},
								items: [
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.variedPrice.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.variedPrice,
										tooltip: true,
										renderer: 'renderPrice'
									},
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.variedPriceDiscount.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.variedPriceDiscount,
										tooltip: true,
										renderer: 'renderPercentage'
									},
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.variedPriceDiscountAmount.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.variedPriceDiscountAmount,
										tooltip: true,
										renderer: 'renderPrice'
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
								xtype: 'fieldset',
								title: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.miscellaneous.TITLE,
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								defaults: {
									xtype: 'bcDisplayField'
								},
								items:[
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.subsidingOfFinancingRate.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.subsidingOfFinancingRate,
										tooltip: true,
										renderer: 'renderPrice'
									},
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.serviceContractMaintenance.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.serviceContractMaintenanceAmount,
										tooltip: true,
										renderer: 'renderPrice'
									},
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.warrantyConditions.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.warrantyConditionsAmount,
										tooltip: true,
										renderer: 'renderPrice'
									},
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.otherSubsidiaryBonusPercentage.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.otherSubsidiaryBonusPercentage,
										tooltip: true,
										renderer: 'renderPercentage'
									},
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.otherSubsidiaryBonusAmount.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.otherSubsidiaryBonusAmount,
										tooltip: true,
										renderer: 'renderPrice'
									},
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.performancePrimePercentage.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.performancePrimePercentage,
										tooltip: true,
										renderer: 'renderPercentage'
									},
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.performancePrimePercentageAmount.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.performancePrimePercentageAmount,
										tooltip: true,
										renderer: 'renderPrice'
									},
									{
										fieldLabel: PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog.transportationCost.LABEL,
										metadata: PSAFS.modelGen.protocol.profitability.ProfitabilityStudyCarModelDetailOTOModel.metadata.transportationCost,
										tooltip: true,
										renderer: 'renderPrice'
									}
								]
							}
						]
					}
				]
			}
		]
	}
});