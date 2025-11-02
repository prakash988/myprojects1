/**
 * Report-Archiv Portlet controller
 *
 * @author solan
 * @since 24-07-2019
 */
Ext.define('HDSM.view.dashboard.ReportArchivPortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.hdsmReportArchivPortletController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.ResourceUtils',
		'BC.utils.RequestUtils',
		'BC.utils.LinkUtils',
		'HDSM.i18n'
	],

	onRefresh: function () {
		this.onLoadBasicInfoPortlet();
		this.createLinkPortlet();
	},

	onLoadBasicInfoPortlet: function () {
		const view = this.getView();
		const vm = this.getViewModel();

		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'reportArchiv/readPortletBasicInfo.json',
				tContext: vm.get('tContext'),
				params: null
			})
			.then(function (result) {
				/**
				 * @type {HDSM.reportarchiv.ReportArchivPortletOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					vm.get('reportArchiveGridStore').setData(data.reportTypesPortletData);
					view.setLoading(false);
				}
			})
			.done();
	},

	onButtonClick: function (btn) {
		const vm = this.getViewModel();
		const cPermissionLevel = BC.EnumMetadata.permissionLevel.constants;
		const permissionEnabled = cPermissionLevel.ENABLED.name;
		let reportArchiveRight = vm.get('benutzerReportArchiveRecht');
		if (reportArchiveRight) {
			if (reportArchiveRight.BROWSE.permissionLevel === permissionEnabled) {
				const xtypeBrowse = this.getView().getReportArchivBrowseTabConfig().xtype;
				HDSM.view.main.MainTabPanel.openTab({
					xtype: xtypeBrowse,
					isSingleInstance: true
				})
			}
		}
	},


	openTabFromLink: function () {
		const cPermissionLevel = BC.EnumMetadata.permissionLevel.constants;
		const permissionEnabled = cPermissionLevel.ENABLED.name;
		let tab;
		let reportArchiveRight = BC.Benutzer.rights.BCnReportArchivRecht;
		if (reportArchiveRight) {
			if (reportArchiveRight.BROWSE.permissionLevel === permissionEnabled) {
				// browse tab
				const xtypeBrowse = this.getView().getReportArchivBrowseTabConfig().xtype;
				tab = function () {
					HDSM.view.main.MainTabPanel.openTab({
						xtype: xtypeBrowse,
						isSingleInstance: true
					});
				}
			}
		}
		return tab;
	},

	/**
	 * create tab config, return object
	 * @param xtype
	 * @param idHaendler
	 */
	createTabConfig: function (xtype, idHaendler = null) {
		const vm = this.getViewModel();
		const planerType = vm.get('planerType');
		let mergedTabConfig = {};
		let defaultTabConfig = {
			xtype: xtype,
			planerType: planerType,
			// if idHaendler is passed, then preselectedJahr is send to the view
			preselectedJahr: idHaendler ? new Date().getFullYear() : null
		};
		// if idHaendler is passed, then idHaendler is send to viewModel for tab
		if (idHaendler) {
			mergedTabConfig = Object.assign({
				viewModel: {
					data: {
						idHaendler: idHaendler
					}
				}
			}, defaultTabConfig);
		} else {
			mergedTabConfig = defaultTabConfig;
		}
		return mergedTabConfig;
	},

	/**
	 * Create link for portlet
	 */
	createLinkPortlet: function () {
		const field = this.lookupReference('zumArchiv');
		field.setHtml(
			BC.utils.LinkUtils.generateLink(
				HDSM.i18n.text.ZUM_ARCHIV,
				this.openTabFromLink()
			));
	},

	onReportArchivePortletTextRenderer: function (value, metaData, record) {
		const idReport = record.data.idReportArchiv,
			request = {};
		if (Ext.isString(value) && !Ext.isEmpty(value)) {
			request.id = idReport;
			return BC.utils.LinkUtils.generateLink(value, function () {
				BC.utils.ResourceUtils.downloadDocument(
					'reportArchiv/readBrowseReportDocument.downmedia',
					request,
					true
				);
			}, value);
		}
		return '';
	},

	onReportArchivePortletDateRenderer: function (value, metaData, record) {
		let newValue = '';
		if(value){
			newValue = HDSM.i18n.text.ERSTELLT + ' ' + Ext.String.format(Ext.Date.format(value,'d.m.Y')) + '  '
				+ Ext.Date.format(value,'H:i:s');
		}
		return newValue;
	}
});
