/**
 * TODO - add description
 *
 * @author simon.kohout
 * @since 20.06.2019
 */
Ext.define('SDSC.component.article.ArticleNavigationModel', {
	extend: 'Ext.dataview.NavigationModel',
	alias: 'navmodel.articlelist',

	privates: {
		doFocus: function () {
			// Fix for ckeditor "looses focus" bug in IE 11 - SEASC-1427
			if (!Ext.isIE) {
				this.callParent(arguments)
			}
		}
	}
});