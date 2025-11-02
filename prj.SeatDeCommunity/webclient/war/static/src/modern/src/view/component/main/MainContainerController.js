/**
 * MainContainerController
 *
 * @author Sreeraj Rajappan
 * @since 19-11-2018
 */
Ext.define('SDSC.view.component.main.MainContainerController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscMainContainerController',

	onLayoutReconfigure: function () {
		var me = this,
			v = me.getView(),
			carouselItems = v.getItems();

		carouselItems.each(function (item) {
			item.on('activate', function () {
				item.fireEvent('reconfigureLayout');
			});
		});
	}
});