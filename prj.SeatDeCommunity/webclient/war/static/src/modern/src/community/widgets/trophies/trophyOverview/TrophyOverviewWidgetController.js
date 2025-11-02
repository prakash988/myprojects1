/**
 *
 * @author adam.dressler
 * @since 13.06.2019
 */
Ext.define('SDSC.community.widgets.trophies.trophyOverview.TrophyOverviewWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscTrophyOverviewWidgetController',

	requires: [
		'BC.utils.RequestUtils',
		'SDSC.component.trophies.TrophyShelfContainer'
	],

	onTrophyOverviewRefresh: function () {
		var view = this.getView(),
			vm = this.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'trophies/readTrophyOverview.json',
				params: {
					trophyShelfSize: 5
				}
			})
			.then(function (result) {

				/** @type {SDSC.competition.trophy.TrophyOverviewOTO} */
				var data = result.data;

				if (result.success) {
					vm.set('year', data.year);

					view.removeAll();
					data.trophyShelfList.forEach(function (shelf, index, array) {
						if (shelf.length) {
							view.add({
								xtype: 'sdscTrophyShelfContainer',
								isFirstShelf: index === 0,
								trophies: shelf,
								cls: (index === array.length - 1) ? 'last-shelf' : ''
							})
						}
					})
				}
			})
			.done();
	}

});