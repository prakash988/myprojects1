/**
 * Current Customer Contract Detail
 *
 * @author adam.dressler
 * @since 07.03.2018
 */
Ext.define('PSAFS.view.customerUser.contract.CurrentCustomerContractDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCurrentCustomerContractDetailTab',

	requires: [
		'BC.component.grid.GridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.grid.column.RowNumberer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusInfoOTOModel',
		'PSAFS.view.customerUser.contract.CurrentCustomerContractDetailTabController',
		'PSAFS.view.customerUser.contract.CurrentCustomerContractDetailTabViewModel'
	],

	uses: [
		'PSAFS.view.customerUser.certificate.CustomerContractEmployeeCertificateDetailDialog'
	],

	viewModel: { type: 'psafsCurrentCustomerContractDetailTabViewModel' },
	controller: /*  */ 'psafsCurrentCustomerContractDetailTabController',

	listeners: {
		render: 'onRefresh',
		refresh: 'onRefresh'
	},

	lazyItems: [
		{ xtype: 'psafsCustomerContractEmployeeCertificateDetailDialog', lazyConfigName: 'detailDialog' }
	],

	title: PSAFS.i18n.text.customer.contract.title.CURRENT_CUSTOMER_CONTRACT,

	bbar: [
		'->',
		PSAFS.component.Button.createButtonNew({
			text: PSAFS.i18n.keys.customer.contract.button.label.CREATE_CUSTOMER_CONTRACT_CERTIFICATE,
			handler: 'onCreateCertification',
			hidden: true,
			bind: {
				behavior: '{certificateCreationPermission}'
			}
		})
	],

	items: [
		{
			xtype: 'container',
			hidden: true,
			bind: {
				hidden: '{contractStateExpired}'
			},
			padding: 10,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'container',
					bind: {
						html: '{validitySinceUntil}'
					}
				},
				{
					xtype: 'container',
					style: 'padding-top: 5px; padding-right: 10px;',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					height: 520,
					items: [
						{
							xtype: 'bcGridPanel',
							border: true,
							maxHeight: 500,
							width: 500,
							style: 'padding-top:21px; border-bottom: 1px; border-bottom-style: double;border-bottom-color: #cccccc;',
							bind: {
								store: '{CarModelBonusListStore}'
							},
							columns: function () {
								var metaData = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusInfoOTOModel.metadata,
									getCol = BC.utils.ClassicGridUtils.getColumnByType;

								return [
									{ xtype: 'rownumberer' },
									getCol({
										text: PSAFS.i18n.text.customer.contract.grid.CARMODELNAME,
										flex: 1,
										cellTooltip: true,
										metadata: metaData.carModelName
									}),
									getCol({
										text: Ext.String.format('{0} <br /> {1}', PSAFS.i18n.text.common.text.REFERENCE, '"'
											+ PSAFS.i18n.text.customer.contract.grid.CARMODELCOMMENT + '"'),
										width: 100,
										style: 'text-align: center',
										cellTooltip: true,
										metadata: metaData.carModelComment
									}),
									getCol({
										text: Ext.String.format('{0} <br /> {1}', PSAFS.i18n.text.customer.contract.grid.DISCOUNT, PSAFS.i18n.text.common.grid.INPERCENTAGE),
										cellTooltip: true,
										style: 'text-align: center',
										align: 'center',
										width: 90,
										metadata: metaData.discount
									})
								]
							}
						},
						{
							xtype: 'fieldset',
							title: '<strong>' + PSAFS.i18n.text.customer.contract.detail.title.FORMULARS + '</strong>',
							width: 130,
							height: 65,
							maxHeight: 65,
							style: 'margin-left: 20px',
							layout: {
								type: 'hbox'
							},
							items: [
								PSAFS.component.Button.createButtonPdf({
									text: PSAFS.i18n.text.customer.contract.btn.label.APPENDIXA,
									iconCls: 'icon-pdf14',
									handler: 'onGenerateCustomerContractAppendixAReport',
									disabled: true,
									bind: {
										behavior: '{reportGenerationPermission}'
									}
								})
							]
						}
					]
				},
				{
					html: PSAFS.i18n.text.customer.contract.text.CONTRACT_INFO
				}
			]
		},
		{
			html: PSAFS.i18n.text.customer.contract.text.NO_ACTIVE_CONTRACT,
			padding: 10,
			hidden: true,
			bind: {
				hidden: '{!contractStateExpired}'
			}
		}
	]
});