/**
 * News portlet
 *
 * @author adam.dressler
 * @since 06.12.2017
 */
Ext.define('PSAFS.view.dashboard.NewsPortlet', {
	extend: 'BC.component.dashboard.Portlet',
	alias: 'part.psafsNewsPortlet',

	requires: [
		'BC.component.form.FormPanel',
		'BC.i18n',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'BC.utils.LinkUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.session.UserSessionInfoOTOModel',
		'PSAFS.view.dashboard.NewsPortletController',
		'PSAFS.view.dashboard.NewsPortletViewModel',
		'PSAFS.view.news.NewsBrowseTab'
	],

	viewTemplate: {

		title: PSAFS.i18n.text.news.dashboard.title.NEWS,

		controller: /*  */ 'psafsNewsPortletController',
		viewModel: { type: 'psafsNewsPortletViewModel' },

		collapsible: false,

		width: 420,
		height: BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.isCustomerUser.name] ? 458 : 225,
		portletButtonConfig: {
			iconCls: BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.isCustomerUser.name] === true
				? 'psafs-dashboard-customer-news-button'
				: 'psafs-dashboard-news-button',
			width: 130,
			height: 130,
			margin: '0 0 0 0',
			padding: '0',
			handler: 'onButtonClick'
		},

		getNewsBrowseTabConfig: function () {
			return {
				xtype: 'psafsNewsBrowseTab'
			};
		},

		listeners: {
			refresh: 'onRefresh'
		},

		items: [{
			xtype: 'bcFormPanel',
			bindToRecord: 'newsItemList',
			layout: 'fit',
			width: 280,
			height: BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.isCustomerUser.name] ? 403 : 170,
			scrollable: 'y',
			bodyStyle: 'position: absolute; top: 0; left: 0; right: 0; bottom: 0;',
			padding: 0,
			bodyPadding: 0,
			items: [{
				xtype: 'component',
				reference: 'tplComponent',
				scrollable: 'y',
				bind: {
					data: '{newsData}'
				},
				tpl: '{systemMsgTemplate}'
			}]
		}]
	},
	displayForm: function (instance, currentConfig, callback, scope) {
		callback.call(scope || this, {
			systemMsgTemplate: new Ext.XTemplate(
				"<tpl for='news'>",
				'<div style="padding-top:5px!important;padding-bottom:5px!important;line-height: initial;">',
				'<div>{[this.formatDate(values.validSince)]}:</div>',
				'<b data-qtip="<b>{title}</b>">{title}</b>',
				'</div>',

				BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.isCustomerUser.name] === true
					? '<div style="width:260px!important;" data-qtip="{description}">'
					: '<div style="text-overflow:ellipsis!important; ' +
					'overflow:hidden!important; ' +
					'white-space:nowrap !important; ' +
					'display:inline-block !important; ' +
					'width:260px!important;" ' +
					'data-qtip="{description}">',
				'{description}',
				'</div>',
				'<tpl if="document">' +
				'<div style=" overflow:hidden; white-space:nowrap; text-overflow: ellipsis;">' +
				'Dokument: {[this.getLink(values.document)]}' +
				'</div>' +
				'</tpl>',
				'</div>',
				'</tpl>',

				'<tpl if="values.news.length===0">',
				'<div style="padding-top:10px!important;">',
				BC.i18n.text.common.msg.noDataAvailableInGrid.TEXT,
				'<div>',
				'</tpl>',
				{
					formatDate: function (date) {
						return BC.utils.DateUtils.formatDate(date, BC.utils.ComponentConstants.dateFormat.dateOnly)
					},
					getLink: function (document) {
						return BC.utils.LinkUtils.generateLink(document.text, function () {
							BC.utils.ResourceUtils.downloadDocument("system/readDocument.downmedia", { "docId": document.id }, true);
						}, document.text);
					}
				}
			)
		});
	}
});
