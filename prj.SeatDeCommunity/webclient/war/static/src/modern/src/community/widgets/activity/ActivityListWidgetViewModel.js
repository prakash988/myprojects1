/**
 * ActivityList Widget ViewModel
 *
 * @author petr.darbujan
 * @since 23.04.2019
 */
Ext.define('SDSC.community.widgets.activity.ActivityListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscActivityListWidgetViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.community.forum.ForumCategoryViewOTOModel'
	],

	stores: {
		activityStore: {
			type: 'bcGridStore',
			url: 'activity/readActivityBrowseView.json',
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			},
			pageSize: 12
		}
	},

	formulas: {
		createButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.forumTopicCreationPermissionLevel.name
		)
	}
});