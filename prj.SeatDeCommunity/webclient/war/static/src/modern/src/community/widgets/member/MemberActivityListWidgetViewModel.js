/**
 *
 * @author adam.dressler
 * @since 03.12.2018
 */
Ext.define('SDSC.community.widgets.member.MemberActivityListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscMemberActivityListWidgetViewModel',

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
			}
		}
	},

	formulas: {
		createButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.forumTopicCreationPermissionLevel.name
		)
	}
});