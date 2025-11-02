/**
 * News browse tab
 *
 * @author Adam Dressler
 * @since 05-12-2017
 */
Ext.define('PSAFS.view.news.NewsBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsNewsBrowseTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.LinkUtils',
		'BC.utils.ResourceUtils',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.news.NewsBrowseViewOTOModel',
		'PSAFS.modelGen.news.NewsItemOTOModel',
		'PSAFS.view.news.NewsBrowseTabController',
		'PSAFS.view.news.NewsBrowseTabViewModel',
		'PSAFS.view.news.NewsDetailDialog'
	],

	uses: [
		'BC.utils.ClassicGridUtils'
	],

	viewModel: { type: 'psafsNewsBrowseTabViewModel' },
	controller: 'psafsNewsBrowseTabController',

	title: PSAFS.i18n.text.news.title.NEWS,

	layout: 'fit',

	lazyItems: [
		{ xtype: "psafsNewsDetailDialog", lazyConfigName: 'newsDetailDialog' }
	],

	listeners: {
		activate: 'onActivateRefresh'
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonEdit({
			handler: 'onBtnEdit',
			disabled: true,
			hidden: true,
			modeBehavior: undefined,
			bind: {
				behavior: '{detailBtnBehavior}'
			}
		}),
		PSAFS.component.Button.createButtonNew({
			text: PSAFS.i18n.text.news.btn.CREATENEWS,
			handler: 'onBtnNew',
			modeBehavior: undefined,
			bind: {
				behavior: '{createNewsBehavior}'
			}
		}),
		PSAFS.component.Button.createButtonDetail({
			handler: 'onBtnDetail',
			disabled: true,
			hidden: true,
			modeBehavior: undefined,
			bind: {
				behavior: '{detailBtnBehavior}'
			}
		})
	],
	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedNewsRecord}',
				gridConfig: '{gridConfigCode}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.news.NewsBrowseViewOTOModel.metadata.newsListExportPermissionLevel.name
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			columns: function () {
				var metaData = PSAFS.modelGen.news.NewsItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.news.field.label.ACTIVE,
						tooltip: PSAFS.i18n.text.news.field.label.ACTIVE,
						metadata: metaData.isActive,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						}
					}),
					getCol({
						text: PSAFS.i18n.text.news.field.label.VALIDSINCE,
						tooltip: PSAFS.i18n.text.news.field.label.VALIDSINCE,
						metadata: metaData.validSince,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.news.field.label.VALIDUNTIL,
						tooltip: PSAFS.i18n.text.news.field.label.VALIDUNTIL,
						metadata: metaData.validUntil,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.news.field.label.TITLE,
						tooltip: PSAFS.i18n.text.news.field.label.TITLE,
						metadata: metaData.title,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.news.field.label.DESCRIPTION,
						tooltip: PSAFS.i18n.text.news.field.label.DESCRIPTION,
						metadata: metaData.description,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.document.field.label.DOCUMENT,
						tooltip: PSAFS.i18n.text.document.field.label.DOCUMENT,
						metadata: metaData.isDocumentAttached,
						defaultRenderer: function (value, opts, record) {
							if (value) {
								return '<div style="text-align:left; padding-right: 5px; overflow: hidden; text-overflow: ellipsis">' +
									BC.utils.LinkUtils.generateLink(record.get('documentName'), function () {
										BC.utils.RequestUtils
											.ajax({
												url: 'news/verifyNewsDocumentDownload.json',
												params: { newsId: record.get('newsId') }
											})
											.then(function (result) {
													var data = result.data;
													if (result.success && data) {
														BC.utils.ResourceUtils.downloadDocument("system/readDocument.downmedia", { "docId": data.docId }, true);
													}
												}
											)
											.done();
									}, record.get('documentName')) + '</div>';
							}
							return '';
						},
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						}
					})
				]
			}
		}
	]
});
