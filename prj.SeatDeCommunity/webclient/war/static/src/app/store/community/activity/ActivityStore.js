/**
 * Activity store
 *
 * @author jan.milota
 * @since 07.12.2016
 */
Ext.define('SDSC.store.community.activity.ActivityStore', {
	extend: 'BC.data.GridStore',
	alias: 'store.sdscActivityStore',

	uses: [
		'BC.ToMetadata',
		'SDSC.EnumMetadata',
		'SDSC.model.community.activity.ForumArticleActivityItemModel',
		'SDSC.model.community.activity.MemberActivityItemModel',
		'SDSC.model.community.activity.MemberImageActivityItemModel',
		'SDSC.modelGen.community.activity.CommunityActivityItemOTOModel'
	],

	url: 'activity/readActivityBrowseView.json',

	proxy: {
		reader: {
			totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
			rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name,
			$configStrict: false,
			extractRecord: function (node, readOptions, entityType, includes, fieldExtractorInfo) {

				var me = this,
					cCommunityActivityType = SDSC.EnumMetadata.community.CommunityActivityType.constants,
					mCommunityActivityItemOTOModel = SDSC.modelGen.community.activity.CommunityActivityItemOTOModel.metadata,
					modelData, record, model;

				modelData = me.extractModelData(node, fieldExtractorInfo);

				switch (modelData[mCommunityActivityItemOTOModel.activityType.name]) {
					case cCommunityActivityType.MEMBER_DATA_UPDATE.name:
						model = SDSC.model.community.activity.MemberActivityItemModel;
						break;
					case cCommunityActivityType.MEMBER_IMAGE_UPDATE.name:
						model = SDSC.model.community.activity.MemberImageActivityItemModel;
						break;
					case cCommunityActivityType.NEW_MEMBER.name:
						model = SDSC.model.community.activity.MemberActivityItemModel;
						break;
					case cCommunityActivityType.NEW_FORUM_TOPIC_ARTICLE.name:
						model = SDSC.model.community.activity.ForumArticleActivityItemModel;
						break;
					case cCommunityActivityType.NEW_FORUM_TOPIC_RESPONSE.name:
						model = SDSC.model.community.activity.ForumArticleActivityItemModel;
						break;
					default:
						model = SDSC.modelGen.community.activity.CommunityActivityItemOTOModel;
				}

				record = model.create(modelData);
				return record;
			}
		}
	}
});