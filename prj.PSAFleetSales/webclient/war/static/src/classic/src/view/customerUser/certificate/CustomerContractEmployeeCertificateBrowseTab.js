/**
 * Customer Contract Employee Certificate BrowseTab
 *
 * @author adam.dressler
 * @since 08.03.2018
 */
Ext.define('PSAFS.view.customerUser.certificate.CustomerContractEmployeeCertificateBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCustomerContractEmployeeCertificateBrowseTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ResourceUtils',
		'Ext.grid.column.Action',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerContractEmployeeCertificateItemOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateBrowseViewOTOModel',
		'PSAFS.view.customerUser.certificate.CustomerContractEmployeeCertificateBrowseTabController',
		'PSAFS.view.customerUser.certificate.CustomerContractEmployeeCertificateBrowseTabViewModel'
	],

	uses: [
		'PSAFS.view.customerUser.certificate.CustomerContractEmployeeCertificateDetailDialog'
	],


	layout: 'fit',

	viewModel: { type: 'psafsCustomerContractEmployeeCertificateBrowseTabViewModel' },
	controller: 'psafsCustomerContractEmployeeCertificateBrowseTabController',

	title: PSAFS.i18n.text.customer.contract.employeecertificate.title.EMPLOYEE_CERTIFICATE,

	listeners: {
		activate: 'onActivateRefresh'
	},

	lazyItems: [
		{ xtype: 'psafsCustomerContractEmployeeCertificateDetailDialog', lazyConfigName: 'detailDialog' }
	],

	bbar: [
		'->',
		PSAFS.component.Button.createButtonNew({
			text: PSAFS.i18n.text.customer.contract.button.label.CREATE_CUSTOMER_CONTRACT_CERTIFICATE,
			handler: 'onCreateCertification',
			modeBehavior: null,
			bind: {
				behavior: '{certificateCreationPermission}'
			}
		}),
		PSAFS.component.Button.createButtonDetail({
			handler: 'onCertificateDetail',
			disabled: true,
			bind: {
				disabled: '{!selectedCertificationRecord}'
			}
		})
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{carModelBonusListStore}',
				selection: '{selectedCertificationRecord}',
				gridConfig: '{gridConfigCode}'
			},

			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonNew({
						text: PSAFS.i18n.text.customer.contract.button.label.CREATE_CUSTOMER_CONTRACT_CERTIFICATE,
						handler: 'onCreateCertification',
						modeBehavior: null,
						bind: {
							behavior: '{certificateCreationPermission}'
						}
					})
				],
				prependButtons: true
			},

			exportConfig: {
				permissionFieldName: PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateBrowseViewOTOModel.metadata.customerContractEmployeeCertificateListExportPermissionLevel.name
			},

			flex: 1,
			listeners: {
				itemdblclick: 'onCertificateDetail'
			},

			viewConfig: {
				markDirty: false
			},

			columns: function () {
				var metaData = PSAFS.modelGen.customer.CustomerContractEmployeeCertificateItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType,

					pdfColumn ={
						xtype: 'actioncolumn',
						sortable: false,
						menuDisabled: true,
						hideable: false,
						tooltip: null,
						metadata: metaData.customerContractEmployeeCertificateId,
						text: PSAFS.i18n.keys.customer.contract.employeecertificate.field.label.PDFDOWNLOAD,
						// width: 80,
						style: 'width:95px !important',
						items: [{
							iconCls: 'x-fa fa-file-pdf-o x-fa fa-file-pdf-o center-content icon-red',
							handler: function (grid, rowIndex) {
								var docId = grid.getStore().getAt(rowIndex).get('customerContractEmployeeCertificateId');

								if (docId) {
									return BC.utils.ResourceUtils.generateAndDownloadDocument({
										refreshType: 'wait',
										context: { mandantContext: this.lookupViewModel().get('mandantContext') },
										requestConfig: {
											url: 'customer/readCustomerContractEmployeeCertificateReport.json',
											params: {
												docId: docId,
												mandantContext: this.lookupViewModel().get('mandantContext')
											}
										}
									}, true);
								}
							}
						}]
					},
					onCheckBoxColumnClick = function (grid, rowIndex) {
						var record = grid.getStore().getAt(rowIndex),
							isUsed = record.get('isUsed'),
							canEdit = record.get('customerContractEmployeeCertificateIsUsedFlagModificationPermissionLevel') ;

						if (canEdit === BC.utils.BehaviorUtils.behaviors.ENABLED.name){
							this.lookupController().modifyCustomerContractEmployeeCertificateIsUsed(record.get('customerContractEmployeeCertificateId'), !record.get('isUsed'));
							grid.getStore().getAt(rowIndex).set('isUsed', !isUsed);
						}
					};

					checkBoxColumn = getCol({
						xtype: 'actioncolumn',
						sortable: false,
						menuDisabled: true,
						hideable: false,
						text: PSAFS.i18n.keys.customer.contract.employeecertificate.field.label.ISUSED,
						tooltip: null,
						metadata: metaData.isUsed,
						width: 50,
						items: [
							{
								getClass: function (v, meta, rec) {
									if (rec.get('isUsed')){
										return 'x-fa fa-check-square-o icon-center-checked'
									}else{
										return 'x-fa fa-square-o icon-center'
									}
								},
								handler: onCheckBoxColumnClick
							},
							{
								iconCls: 'x-fa fa-pencil icon-right',
								getClass: function (v, meta, rec) {
									if (rec.get('isUsed')){
										return 'x-fa fa-pencil icon-right-checked'
									}else{
										return 'x-fa fa-pencil icon-right'
									}
								},
								handler: onCheckBoxColumnClick
							}
						]
					});

				delete pdfColumn.filter;

				return [
					getCol({
						text: PSAFS.i18n.keys.customer.contract.employeecertificate.field.label.GENERATEDAT,
						cellTooltip: true,
						metadata: metaData.generatedAt
					}),
					getCol({
						text: PSAFS.i18n.keys.customer.contract.employeecertificate.field.label.GENERATEDBY,
						cellTooltip: true,
						metadata: metaData.generatedByUserName
					}),
					getCol({
						text: PSAFS.i18n.keys.customer.contract.employeecertificate.field.label.EMPLOYEENAME,
						cellTooltip: true,
						metadata: metaData.employeeName
					}),
					getCol({
						text: PSAFS.i18n.keys.common.field.label.STREET,
						cellTooltip: true,
						metadata: metaData.street
					}),
					getCol({
						text: PSAFS.i18n.keys.common.field.label.STREETNUMBER,
						cellTooltip: true,
						metadata: metaData.streetNumber
					}),
					getCol({
						text: PSAFS.i18n.keys.common.field.label.ZIP,
						cellTooltip: true,
						metadata: metaData.zip
					}),
					getCol({
						text: PSAFS.i18n.keys.common.field.label.CITY,
						cellTooltip: true,
						metadata: metaData.city
					}),
					getCol({
						text: PSAFS.i18n.keys.news.field.label.VALIDUNTIL,
						cellTooltip: true,
						metadata: metaData.validUntil
					}),
					getCol({
						text: PSAFS.i18n.keys.customer.contract.employeecertificate.field.label.CERTIFICATENUMBER,
						cellTooltip: true,
						metadata: metaData.certificateNumber
					}),
					pdfColumn,
					checkBoxColumn
				]
			}
		}
	]
});