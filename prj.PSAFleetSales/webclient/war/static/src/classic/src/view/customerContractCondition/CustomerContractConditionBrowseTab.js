/**
 * CustomerContractCondition BrowseTab
 *
 * @author User
 * @since 30-08-2019
 */
Ext.define('PSAFS.view.customerContractCondition.CustomerContractConditionBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCustomerContractConditionBrowseTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'BC.utils.LinkUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.IconClassMap',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CustomerContractConditionItemOTOModel',
		'PSAFS.modelGen.news.NewsItemOTOModel',
		'PSAFS.view.customerContractCondition.CustomerContractConditionBrowseTabController',
		'PSAFS.view.customerContractCondition.CustomerContractConditionBrowseTabViewModel'
	],

	title: PSAFS.i18n.text.KONDITIONSTABELLEN,

	viewModel: { type: 'psafsCustomerContractConditionBrowseTabViewModel' },
	controller: 'psafsCustomerContractConditionBrowseTabController',

	items: [{
		xtype: 'bcBrowseGridPanel',
		gridConfig: PSAFS.EnumMetadata.grid.CustomerContractConditionGridViewType.constants.DEFAULT.name,
		bind: {
			store: '{gridStore}',
			selection: '{selectedRec}'
		},
		columns: function () {
			var metadata = PSAFS.modelGen.admin.CustomerContractConditionItemOTOModel.metadata,
				getCol = BC.utils.ClassicGridUtils.getColumnByType;

			return [
				getCol({
					text: PSAFS.i18n.text.MODELLSET_ID,
					tooltip: PSAFS.i18n.text.MODELLSET_ID,
					metadata: metadata.carModelSetCode,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.keys.customer.field.label.CONTRACTTYPE,
					tooltip: PSAFS.i18n.keys.customer.field.label.CONTRACTTYPE,
					metadata: metadata.customerContractTypeName,
					cellTooltip: true,
					filter: {
						xtype: 'bcLocalizedEnumCombo',
						bind: {
							store: '{contractTypeNameStore}'
						},
						listConfig: {
							minWidth: 240
						},
						getSubmitValue: function () {

							var rawValue = this.getRawValue();
							return rawValue;
						}
					}
				}),
				getCol({
					text: PSAFS.i18n.text.AKTUELL_AKTIV,
					tooltip: PSAFS.i18n.text.AKTUELL_AKTIV,
					metadata: metadata.active,
					cellTooltip: true,
					iconMapper: PSAFS.IconClassMap,
					iconOnly: true,
					filter: {
						xtype: 'bcBooleanCombo',
						iconMapper: PSAFS.IconClassMap,
						addEmptyValue: true
					}
				}),
				getCol({
					text: PSAFS.i18n.text.GULTIG_VON,
					tooltip: PSAFS.i18n.text.KONDITIONEN_GULTIG_VON,
					metadata: metadata.validSince,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.GULTIG_BIS,
					tooltip: PSAFS.i18n.text.KONDITIONEN_GULTIG_BIS,
					metadata: metadata.validUntil,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.ANZAHL_MODELLE,
					tooltip: PSAFS.i18n.text.ANZAHL_DER_MODELLZEILEN_IN_DER_KONDITIONSTABELLE,
					metadata: metadata.carModelCount,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.IMPORTIERT_AM,
					tooltip: PSAFS.i18n.text.IMPORTIERT_AM,
					metadata: metadata.createdAt,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.IMPORTIERT_DURCH,
					tooltip: PSAFS.i18n.text.IMPORTIERT_DURCH,
					metadata: metadata.createdByUserName,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.DATEINAME,
					tooltip: PSAFS.i18n.text.NAME_DER_IMPORTIERTEN_DATEI,
					metadata: metadata.documentName,
					cellTooltip: true,
					renderer: 'documentColumnRenderer'
				}),
				getCol({
					text: PSAFS.i18n.text.ANZAHL_VERTRAGE,
					tooltip: PSAFS.i18n.text.ANZAHL_VERTRAGE__IN_DER_DIE_KONDITION_GENUTZT_WIRD,
					metadata: metadata.customerContractCount,
					cellTooltip: true
				}),
				getCol({
					text: PSAFS.i18n.text.ANZAHL_ANTRAGE,
					tooltip: PSAFS.i18n.text.ANZAHL_PRAMIENANTRAGE__IN_DER_DIE_KONDITION_GENUTZT_WIRD,
					metadata: metadata.carBonusApplicationCount,
					cellTooltip: true
				}),
				{
					text: PSAFS.i18n.text.DOWNLOAD,
					tooltip: PSAFS.i18n.text.KONDITIONSTABELLE_HERUNTERLADEN,
					metadata: PSAFS.modelGen.news.NewsItemOTOModel.metadata.isDocumentAttached,
					defaultRenderer: function (value, opts, record) {
						var vm = this.lookupViewModel();
						return '<div style="text-align:center; padding-right: 5px; overflow: hidden; text-overflow: ellipsis">' +
							BC.utils.LinkUtils.generateLink("<span class='x-fa fa-file-excel-o'></span>", function (me) {
								BC.utils.ResourceUtils.generateAndDownloadDocument({
									refreshType: 'wait',
									requestConfig: {
										url: 'admin/readCustomerContractConditionBrowseViewExportAsyncProcess.json',
										params: BC.utils.RequestUtils.encodeRequestParams({
											customerContractConditionId: record.get('customerContractConditionId'),
											mandantContext: vm.get('mandantContext')
										})
									}
								}, true);
							}, '', true) + '</div>';
					}
				}
			]
		}
	}]
});
