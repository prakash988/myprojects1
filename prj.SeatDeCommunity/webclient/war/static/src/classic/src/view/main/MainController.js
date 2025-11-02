/**
 * Main controller that serves as a router as well. Has to be in classic since routing will be toolkit specific.
 *
 * @author jan.milota
 * @since 29.09.2016
 */
Ext.define('SDSC.view.main.MainController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscMainController',

	requires: [
		'SDSC.i18n'
	],

	uses: [
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'BCQRZ.view.job.QuartzJobBrowseTab',
		'Ext.util.Base64',
		'Ext.util.History',
		'SDSC.view.admin.CustomWidgetConfiguration',
		'SDSC.view.community.forum.Category',
		'SDSC.view.community.forum.Forum',
		'SDSC.view.community.forum.Topic',
		'SDSC.view.community.home.Home',
		'SDSC.view.community.member.MemberDetail',
		'SDSC.view.community.member.MemberList',
		'SDSC.view.community.search.SearchResult'
	],

	routes: (function () {

		var routes = {},
			addBase64Route = function (url, handler) {
				routes[url] = handler;
				routes[url + '/:params'] = {
					action: handler,
					conditions: { ':params': '((?:[A-Za-z0-9+/]{4})*(?:[A-Za-z0-9+/]{2}==|[A-Za-z0-9+/]{3}=)?)' }
				};
			};

		addBase64Route('home', 'onHome');
		addBase64Route('forum', 'onForum');
		addBase64Route('category', 'onCategory');
		addBase64Route('topic', 'onTopic');
		addBase64Route('members', 'onMembers');
		addBase64Route('member', 'onMember');
		addBase64Route('search', 'onSearchResult');
		addBase64Route('custom_widget_configuration', 'onCustomWidgetConfiguration');
		addBase64Route('quartzJobs', 'onQuartzJobs');

		return routes;
	})(),

	onHome: function (params) {
		this.activateTab({ xtype: 'sdscHome' }, params);
	},

	onForum: function (params) {
		this.activateTab({ xtype: 'sdscForum' }, params);
	},

	onCategory: function (params) {
		this.activateTab({ xtype: 'sdscCategory' }, params);
	},

	onTopic: function (params) {
		this.activateTab({ xtype: 'sdscTopic' }, params);
	},

	onMembers: function (params) {
		this.activateTab({ xtype: 'sdscMemberList' }, params);
	},

	onMember: function (params) {
		this.activateTab({ xtype: 'sdscMemberDetail' }, params);
	},
	onSearchResult: function (params) {
		this.activateTab({ xtype: 'sdscSearchResult' }, params);
	},
	onCustomWidgetConfiguration: function (params) {
		this.activateTab({ xtype: 'sdscCustomWidgetConfiguration' }, params);
	},
	onQuartzJobs: function (params) {
		this.activateTab({
			xtype: 'bcqrzQuartzJobBrowseTab',
			padding: 10,
			defaultButtons: false
		}, params, {
			controllerUrl: 'admin'
		});
	},

	tabCacheHead: null,
	tabBufferSize: 10,

	activateTab: function (tab, encodedParams, defaultData) {
		var params = encodedParams ? Ext.JSON.decode(Ext.util.Base64.decode(encodedParams)) : {},
			data = defaultData ? Ext.apply({}, defaultData, params) : params,
			i = -1, t, prev;

		t = this.tabCacheHead;
		while (t) {
			if (t.rawParams === params && t.tab.xtype === tab.xtype) {
				if (prev) {
					prev.next = t.next;
					t.next = this.tabCacheHead;
					this.tabCacheHead = t;
				}
				t.tab.getViewModel().set(data);
				t = SDSC.MainTabPanel.setActiveTab(t.tab);
				return t;
			}
			prev = t;
			t = t.next;
		}
		t = {
			rawParams: params,
			tab: tab = SDSC.MainTabPanel.setActiveTab(Ext.apply(tab, {
				viewModel: { data: data }
			})),
			next: this.tabCacheHead
		};
		this.tabCacheHead = t;
		while (t && ++i < this.tabBufferSize) {
			prev = t;
			t = t.next;
		}
		if (i === this.tabBufferSize) {
			while (t) {
				SDSC.MainTabPanel.remove(t.tab);
				t = prev.next = t.next;
			}
		}
		return tab;
	},

	onRender: function () {
		this.redirectTo(Ext.util.History.getHash() || 'home', true);
		Ext.get('loading').fadeOut({
			duration: 1000
		});
	},

	onAdminCmd: function () {
		this.getView().getAdminConsole().show();
	},

	/**
	 * Menu button: "Daily report" - handler
	 */
	onDailyReportButtonClick: function () {
		this.getView().getDailyReportFilterDialog().show();
	},

	/**
	 * Daily report dialog - generate report - button - handler
	 * @param {Ext.button.Button} button
	 */
	onGenerateDailyReport: function (button) {
		var dialog = button.up('bcFormDialogWindow'),
			formValues = dialog.getForm().getForm().getValues(),
			params = {};

		params.startDate = formValues.startDate + ' 00:00:00';
		params.endDate = formValues.endDate + ' 00:00:00';

		dialog.hide();

		// BC.utils.ResourceUtils.generateAndDownloadDocument(
		// 	{
		// 		requestConfig: {
		// 			url: 'admin/generateForumTopicArticleReport.json',
		// 			params: BC.utils.RequestUtils.encodeRequestParams(params)
		// 		}
		// 	},
		// 	true
		// );
		BC.utils.RequestUtils
			.ajax({
				url: 'admin/forumTopicArticleReportData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success && result.data) {
					/**
					 *
					 * @type {SDSC.admin.forum.ForumTopicReportGroupItemOTO[]}
					 */
					var forums = result.data.itemList;
					var r = '<H2>' + SDSC.i18n.text.KEY100 + ' ' + formValues.startDate + ' - ' + formValues.endDate + '</H2>';
					for (var i = 0; i < forums.length; i++) {
						r = r + '<br>';
						r = r + '<h3>' + forums[i].forumName + ' &gt; ' + forums[i].forumCategoryName + ' &gt; ' + forums[i].forumTopicName + '</h3>';
						for (var j = 0; j < forums[i].itemList.length; j++) {
							/**
							 * @type {SDSC.admin.forum.ForumTopicArticleReportItemOTO}
							 */
							var article = forums[i].itemList[j];
							r = r + article.articleChangedAt + '<br>';
							r = r + article.authorName + ':';
							r = r + article.articleText;
							r = r + '<br>';
						}
						r = r + '<div style="border-top: 2px solid #ccc;margin:10 0"> </div>'
					}
					var myWindow = window.open('', '_blank', 'width=1208,height=600,toolbar=yes,menubar=yes,scrollbars=1'),
						doc = myWindow.document;
					doc.getElementsByTagName("body")[0].setAttribute('style', 'font-family: Helvetica');
					doc.write(r);
					doc.title = SDSC.i18n.text.KEY100;
					doc.getElementsByTagName("body")[0].style.fontFamily = "arial";
					doc.close();
					myWindow = null;
				}
			})
			//.always(dlg.setLoading.bind(dlg, false))
			.done();
	},


	onProfitTaxationSalesmanButtonClick: function () {
		BC.utils.ResourceUtils.generateAndDownloadDocument(
			{
				requestConfig: {
					url: 'report/generateProfitTaxationSalesmanReport.json'
				}
			}
			, true);
	},

	onProfitTaxationAdminButtonClick: function () {
		var view = this.getView(),
			dlg = view.getProfitTaxationAdminDialog();
		dlg.show();
	},


	onGenerateProfitTaxationAdminReport: function (button) {
		var dialog = button.up('bcFormDialogWindow'),
			formValues = dialog.getForm().getForm().getValues();


		BC.utils.ResourceUtils.generateAndDownloadDocument(
			{
				requestConfig: {
					url: 'report/generateProfitTaxationAdminReport.json',
					params: {
						salesmanId: formValues.salesman
					}
				},
				finishCallbackFn: function () {
					dialog.close();
				}
			}
			, true);
	}

});
