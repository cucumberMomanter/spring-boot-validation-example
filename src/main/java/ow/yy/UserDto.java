package ow.yy;

import jakarta.validation.GroupSequence;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import ow.yy.validation.UserDtoConstraint;
import ow.yy.validation.ValidationGroups;

import java.util.List;

@GroupSequence({ValidationGroups.FirstPhase.class, ValidationGroups.SecondPhase.class})
interface ValidationOrder { }

@GroupSequence({ValidationGroups.FirstPhase.class, UserDto.class, ValidationGroups.SecondPhase.class})
@UserDtoConstraint(groups = ValidationGroups.SecondPhase.class)
public record UserDto(
        @NotBlank(groups = ValidationGroups.FirstPhase.class)
        String id,
        @NotBlank(groups = ValidationGroups.FirstPhase.class)
        String name,
        @NotEmpty(groups = ValidationGroups.FirstPhase.class)
        List<@Valid AttributeDto> attributes
) { }

@GroupSequence({ValidationGroups.FirstPhase.class, AttributeDto.class, ValidationGroups.SecondPhase.class})
record AttributeDto(
        @NotBlank(groups = ValidationGroups.FirstPhase.class)
        String key,
        @NotBlank(groups = ValidationGroups.FirstPhase.class)
        String value
) { }
