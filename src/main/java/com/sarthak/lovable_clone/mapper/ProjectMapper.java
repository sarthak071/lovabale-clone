package com.sarthak.lovable_clone.mapper;

import com.sarthak.lovable_clone.dto.project.ProjectResponse;
import com.sarthak.lovable_clone.dto.project.ProjectSummaryResponse;
import com.sarthak.lovable_clone.entity.Project;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProjectMapper {
    ProjectResponse toProjectResponse(Project project);

    ProjectSummaryResponse toProjectSummaryResponse(Project project);
}

