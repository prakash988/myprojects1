/**
 *
 * @author adam.dressler
 * @since 17.01.2019
 */
Ext.define('SDSC.community.widgets.member.toc.TocWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscTocWidgetController',

	requires: [
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'SDSC.i18n'
	],

	onRefresh: function () {
		var vm = this.getViewModel(),
			tocCode = this.getView().getWidgetContextData().tocCode,
			businessConditionsLink = BC.utils.LinkUtils.generateLink(SDSC.i18n.text.TEILNAHMEBEDINGUNGEN_ALS_PDF_HERUNTERLADEN, function () {
				BC.utils.ResourceUtils.downloadDocument(
					{ url: 'participation/readBusinessConditions.downmedia' },
					{ tocCode: tocCode },
					false, // download process info,
					undefined
				);
			});

		vm.set('businessConditionsLink', businessConditionsLink);
		vm.set('tocCode', tocCode);

		this.readBusinessConditionsHtml(tocCode);
	},

	readBusinessConditionsHtml: function (tocCode) {
		var me = this,
			iframeContainer = this.getView().lookupReference('iframeContainer'),
			now = '' + Date.now(),
			cls = 'tocIframe-' + now.substr(now.length - 5),
			tocIframe = this.getView().getTocIframe(cls);

		iframeContainer.removeAll(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'participation/readBusinessConditionsHtml.json',
				params: { tocCode: tocCode }
			})
			.then(function (result) {
				var data = result.data;
				if (result.success && data) {
					iframeContainer.add(tocIframe);
					var iframe = document.querySelector("." + cls);
					var link = "<a href='javascript:void(0);' onclick='function onClick(){window.parent.downloadTocCarForm2019()};onClick();'>PDF-Download</a>";
					// iframe.srcdoc = data.html.replace('PDF-Download', link);

					iframe.contentWindow.document.write(data.html);
				} else {
					// view.setLoading(false);
				}
			})
			// .always(view.setLoading.bind(view, false))
			.done();
	}
});