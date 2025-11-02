/**
 * DealerContactPersonSubTab
 *
 * @author Sreeraj Rajappan
 * @since 12-12-2017
 */
Ext.define('PSAFS.view.dealer.contact.DealerContactPersonSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsDealerContactPersonSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.BooleanCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.dealer.DealerPersonBrowseViewOTOModel',
		'PSAFS.modelGen.dealer.DealerPersonItemOTOModel',
		'PSAFS.view.dealer.contact.DealerContactPersonDetailDialog',
		'PSAFS.view.dealer.contact.DealerContactPersonSubTabController',
		'PSAFS.view.dealer.contact.DealerContactPersonSubTabViewModel'
	],

	viewModel: { type: 'psafsDealerContactPersonSubTabViewModel' },
	controller: /*  */ 'psafsDealerContactPersonSubTabController',

	title: PSAFS.i18n.text.common.title.CONTACTPERSON,

	lazyItems: [{
		xtype: 'psafsDealerContactPersonDetailDialog',
		lazyConfigName: 'contactPersonDialog'
	}],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{dealerContactPersonBrowseStore}',
				gridConfig: '{gridConfig}',
				selection: '{selectedRecord}'
			},
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonEdit({
						handler: 'onContactPersonDetailEdit',
						bind: {
							behavior: '{editBtnBehavior}'
						}
					}),
					PSAFS.component.Button.createButtonDetail({
						handler: 'onOpenDetail',
						modeBehavior: undefined,
						disabled: true,
						bind: {
							disabled: '{!selectedRecord}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			listeners: {
				itemdblclick: 'onOpenDetail'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.dealer.DealerPersonBrowseViewOTOModel.metadata.dealerPersonListExportPermissionLevel.name
			},
			columns: function () {

				var getCol = BC.utils.ClassicGridUtils.getColumnByType,
					fDealerDocumentItemOTO = PSAFS.modelGen.dealer.DealerPersonItemOTOModel.metadata;

				return [
					getCol({
						text: PSAFS.i18n.text.dealer.field.label.ACTIVE,
						tooltip: PSAFS.i18n.text.dealer.field.label.ACTIVE,
						metadata: fDealerDocumentItemOTO.isActive,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							triggerAction: 'all',
							forceSelection: true,
							addEmptyValue: true
						},
						cellTooltip: true,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.user.field.label.SSOUSERIDENT,
						tooltip: PSAFS.i18n.text.admin.user.field.label.SSOUSERIDENT,
						metadata: fDealerDocumentItemOTO.ssoUserIdent,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.JOB,
						tooltip: PSAFS.i18n.text.common.field.label.JOB,
						metadata: fDealerDocumentItemOTO.jobName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.SALUTATION,
						tooltip: PSAFS.i18n.text.common.field.label.SALUTATION,
						metadata: fDealerDocumentItemOTO.salutation,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.FIRSTNAME,
						tooltip: PSAFS.i18n.text.common.field.label.FIRSTNAME,
						metadata: fDealerDocumentItemOTO.firstName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.LASTNAME,
						tooltip: PSAFS.i18n.text.common.field.label.LASTNAME,
						metadata: fDealerDocumentItemOTO.lastName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.EMAIL,
						tooltip: PSAFS.i18n.text.common.field.label.EMAIL,
						metadata: fDealerDocumentItemOTO.email,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.PHONE,
						tooltip: PSAFS.i18n.text.common.field.label.PHONE,
						metadata: fDealerDocumentItemOTO.phone,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.MOBILE,
						tooltip: PSAFS.i18n.text.common.field.label.MOBILE,
						metadata: fDealerDocumentItemOTO.mobile,
						cellTooltip: true
					})
				];
			}
		}
	]
});